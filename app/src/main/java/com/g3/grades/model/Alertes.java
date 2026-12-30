package com.g3.grades.model;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.*;

public class Alertes {
    public static class Alerte {
        public final String type, message;
        Alerte(String type, String message) {
            this.type = type;
            this.message = message;
        }
        public String texte() {
            return type + "\n" + message;
        }
    }

    public static List<Alerte> generer(Context context, Tables.Etudiant e) {
        List<Alerte> alertes = new ArrayList<>();
        AppDatabase db = AppDatabase.get(context);
        String programme = (e.specialite + " " + e.niveau).trim();

        Map<Integer, Double> notes = new HashMap<>();
        for (Tables.Note n : db.noteDao().toutes(e.id)) notes.put(n.evaluationId, n.valeur);

        for (int semestre = 1; semestre <= 2; semestre++) {
            // group the grades by module
            Map<Integer, List<Tables.LigneCatalogue>> modules = new LinkedHashMap<>();
            boolean commence = false;
            for (Tables.LigneCatalogue l : db.catalogueDao().lignes(programme, semestre)) {
                modules.computeIfAbsent(l.moduleId, k -> new ArrayList<>()).add(l);
                if (notes.containsKey(l.evaluationId)) commence = true;
            }
            if (!commence) continue;   // no alerts before the first grade

            List<Double> moyennes = new ArrayList<>();
            List<Integer> coefs = new ArrayList<>();
            boolean complet = true;

            for (List<Tables.LigneCatalogue> lignes : modules.values()) {
                String module = lignes.get(0).module + " (Semester " + semestre + ")";
                Map<String, Double> valeurs = new LinkedHashMap<>();
                List<String> manquantes = new ArrayList<>();
                for (Tables.LigneCatalogue l : lignes) {
                    Double note = notes.get(l.evaluationId);
                    valeurs.put(l.type, note);
                    if (note == null) manquantes.add(l.type);
                    if (CalculateurMoyenne.estEliminatoire(note))
                        alertes.add(0, new Alerte("ELIMINATORY GRADE",
                                module + ": " + l.type + " = " + note));
                }
                if (!manquantes.isEmpty()) {
                    complet = false;
                    alertes.add(new Alerte("MISSING GRADE",
                            module + ": " + String.join(", ", manquantes)));
                }
                moyennes.add(CalculateurMoyenne.moyenneModule(valeurs));
                coefs.add(lignes.get(0).coefficient);
            }
            if (complet) {
                alertes.add(new Alerte("SEMESTER AVERAGE AVAILABLE",
                        String.format(Locale.US, "Semester %d: %.2f", semestre,
                                CalculateurMoyenne.moyennePonderee(moyennes, coefs))));
            }
        }

        // specialities added since the last time alerts were read
        List<String> toutes = db.catalogueDao().specialites();
        Set<String> connues = prefs(context).getStringSet("specialites", null);
        if (connues == null) {
            prefs(context).edit().putStringSet("specialites", new HashSet<>(toutes)).apply();
        } else {
            for (String s : toutes)
                if (!connues.contains(s)) alertes.add(new Alerte("NEW SPECIALITY", s));
        }
        return alertes;
    }

    // true = something not read yet (red dot)
    public static boolean nouvelles(Context c, int etudiantId, List<Alerte> alertes) {
        Set<String> vues = prefs(c).getStringSet("vues_" + etudiantId, new HashSet<>());
        for (Alerte a : alertes)
            if (!vues.contains(a.texte())) return true;
        return false;
    }

    public static void marquerLues(Context c, int etudiantId, List<Alerte> alertes) {
        Set<String> vues = new HashSet<>();
        for (Alerte a : alertes) vues.add(a.texte());
        prefs(c).edit().putStringSet("vues_" + etudiantId, vues)
                .putStringSet("specialites",
                        new HashSet<>(AppDatabase.get(c).catalogueDao().specialites()))
                .apply();
    }

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences("alertes", Context.MODE_PRIVATE);
    }
}