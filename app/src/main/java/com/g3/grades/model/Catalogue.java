package com.g3.grades.model;

import android.content.Context;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

class Catalogue {
    // adds what is new in the file; existing ids stay, so grades are kept
    static void charger(Context context, AppDatabase db) {
        List<String[]> lignes = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(
                context.getAssets().open("programmes.txt"), StandardCharsets.UTF_8))) {
            String ligne;
            while ((ligne = r.readLine()) != null) {
                String[] p = ligne.split(";");
                if (!ligne.startsWith("#") && p.length == 7) lignes.add(p);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        db.runInTransaction(() -> {
            for (String[] p : lignes) ajouter(db.catalogueDao(), p);
        });
    }

    private static void ajouter(CatalogueDao dao, String[] p) {
        String complet = p[0].trim();
        int coupe = Math.max(complet.lastIndexOf(" Licence "), complet.lastIndexOf(" Master "));
        String nom = coupe < 0 ? complet : complet.substring(0, coupe);
        String niveau = coupe < 0 ? "" : complet.substring(coupe + 1);

        Integer specialite = dao.idSpecialite(nom);
        if (specialite == null) {
            Tables.Specialite s = new Tables.Specialite();
            s.nom = nom;
            specialite = (int) dao.ajouter(s);
        }
        Integer programme = dao.idProgramme(specialite, niveau);
        if (programme == null) {
            Tables.ProgrammeAcademique a = new Tables.ProgrammeAcademique();
            a.specialiteId = specialite;
            a.niveau = niveau;
            programme = (int) dao.ajouter(a);
        }
        int numero = Integer.parseInt(p[1].trim());
        Integer semestre = dao.idSemestre(programme, numero);
        if (semestre == null) {
            Tables.Semestre s = new Tables.Semestre();
            s.programmeId = programme;
            s.numero = numero;
            semestre = (int) dao.ajouter(s);
        }
        Integer unite = dao.idUnite(semestre, p[2].trim());
        if (unite == null) {
            Tables.Unite u = new Tables.Unite();
            u.semestreId = semestre;
            u.nom = p[2].trim();
            unite = (int) dao.ajouter(u);
        }
        Tables.Module m = new Tables.Module();
        m.uniteId = unite;
        m.nom = p[3].trim();
        m.coefficient = Integer.parseInt(p[4].trim());
        m.credits = Integer.parseInt(p[5].trim());
        Integer module = dao.idModule(unite, m.nom);
        if (module == null) {
            module = (int) dao.ajouter(m);
        } else {
            m.id = module;
            dao.modifier(m);
        }
        for (String type : p[6].split(",")) {
            if (dao.idEvaluation(module, type.trim()) == null) {
                Tables.Evaluation e = new Tables.Evaluation();
                e.moduleId = module;
                e.type = type.trim();
                dao.ajouter(e);
            }
        }
    }
}