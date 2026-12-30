package com.g3.grades.controller;

import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.*;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.R;
import com.g3.grades.model.*;
import java.util.*;

public class ProgrammeActivity extends AppCompatActivity {
    private final float[] largeurs = {3f, 1f, 1f, 2.2f, 1.4f, 1f};

    private static class LigneModule {
        int coef, credits;
        final Map<String, EditText> champs = new LinkedHashMap<>();
        final Map<String, Integer> ids = new HashMap<>();
        TextView moyenne, obtenus;
    }
    private static class LigneUnite {
        final List<LigneModule> modules = new ArrayList<>();
        TextView moyenne, obtenus;
    }
    private static class Cellules {
        LinearLayout notes;
        TextView moyenne, obtenus;
    }
    private static class Bilan {
        double moyenne;
        int credits;
        boolean complet, eliminatoire;
    }

    private final List<LigneUnite> s1 = new ArrayList<>();
    private final List<LigneUnite> s2 = new ArrayList<>();
    private int semestre = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_programme);

        String programme = getIntent().getStringExtra("titre");
        ((TextView) findViewById(R.id.tv_titre)).setText(programme);
        findViewById(R.id.btn_retour).setOnClickListener(v -> finish());

        CatalogueDao dao = AppDatabase.get(this).catalogueDao();
        remplir(findViewById(R.id.table_s1), s1, dao.lignes(programme, 1));
        remplir(findViewById(R.id.table_s2), s2, dao.lignes(programme, 2));

        findViewById(R.id.btn_s1).setOnClickListener(v -> afficher(1));
        findViewById(R.id.btn_s2).setOnClickListener(v -> afficher(2));
        findViewById(R.id.btn_supprimer).setOnClickListener(v -> confirmer());
        charger();
        afficher(1);
    }

    @Override
    protected void onPause() {
        super.onPause();
        sauvegarder();
    }

    private List<LigneModule> modules() {
        List<LigneModule> tous = new ArrayList<>();
        for (LigneUnite u : s1) tous.addAll(u.modules);
        for (LigneUnite u : s2) tous.addAll(u.modules);
        return tous;
    }

    private int moi() {
        Tables.Etudiant e = Comptes.actuel(this);
        return e == null ? 0 : e.id;
    }

    private void charger() {
        Map<Integer, Double> notes = new HashMap<>();
        for (Tables.Note n : AppDatabase.get(this).noteDao().toutes(moi()))
            notes.put(n.evaluationId, n.valeur);
        for (LigneModule m : modules())
            for (Map.Entry<String, EditText> c : m.champs.entrySet()) {
                Double valeur = notes.get(m.ids.get(c.getKey()));
                if (valeur != null) c.getValue().setText(String.valueOf(valeur));
            }
    }

    private void sauvegarder() {
        AppDatabase db = AppDatabase.get(this);
        NoteDao dao = db.noteDao();
        SuiviDao suivi = db.suiviDao();
        Tables.Etudiant e = Comptes.actuel(this);
        int moi = e == null ? 0 : e.id;

        Map<Integer, Double> avant = new HashMap<>();
        for (Tables.Note n : dao.toutes(moi)) avant.put(n.evaluationId, n.valeur);

        boolean change = false;
        int remplies = 0;
        for (LigneModule m : modules())
            for (Map.Entry<String, EditText> c : m.champs.entrySet()) {
                int id = m.ids.get(c.getKey());
                Double valeur = lire(c.getValue());
                Double ancien = avant.get(id);
                if (valeur != null) remplies++;
                if (Objects.equals(valeur, ancien)) continue;
                change = true;
                if (valeur == null) {
                    dao.supprimer(moi, id);
                } else {
                    Tables.Note n = new Tables.Note();
                    n.etudiantId = moi;
                    n.evaluationId = id;
                    n.valeur = valeur;
                    dao.enregistrer(n);
                }
                if (e != null) {   // history, written automatically
                    Tables.Historique h = new Tables.Historique();
                    h.etudiantId = moi;
                    h.date = System.currentTimeMillis();
                    h.action = (ancien == null ? "Added " : valeur == null
                            ? "Deleted " : "Modified ") + suivi.nomEvaluation(id);
                    suivi.ajouter(h);
                }
            }
        if (e == null || !change) return;

        // record: own programme, or one already recorded
        String titre = getIntent().getStringExtra("titre");
        int programme = suivi.idProgramme(titre);
        Tables.DossierAcademique d = suivi.dossier(moi, programme);
        if (d == null && (e.specialite + " " + e.niveau).equals(titre)) {
            d = new Tables.DossierAcademique();
            d.etudiantId = moi;
            d.programmeId = programme;
            d.annee = e.annee;
        }
        if (d == null) return;
        if (remplies == 0) {
            suivi.supprimer(d);
        } else {
            Bilan a = bilan(s1);
            Bilan b = bilan(s2);
            d.moyenne = (a.moyenne + b.moyenne) / 2;
            d.termine = a.complet && b.complet;
            suivi.enregistrer(d);
        }
    }

    private void afficher(int numero) {
        semestre = numero;
        findViewById(R.id.table_s1).setVisibility(numero == 1 ? View.VISIBLE : View.GONE);
        findViewById(R.id.table_s2).setVisibility(numero == 2 ? View.VISIBLE : View.GONE);
        colorer(findViewById(R.id.btn_s1), numero == 1);
        colorer(findViewById(R.id.btn_s2), numero == 2);
        calculer();
    }

    private void calculer() {
        Bilan a = bilan(s1);
        Bilan b = bilan(s2);
        Bilan choisi = semestre == 1 ? a : b;

        ((TextView) findViewById(R.id.tv_resume)).setText("SEMESTER " + semestre
                + " SUMMARY\nSemester Average: " + texte2(choisi.moyenne)
                + "\nTotal Credits: " + choisi.credits
                + (choisi.complet ? "\nResult: " + CalculateurMoyenne.resultat(
                choisi.moyenne, choisi.eliminatoire) : ""));

        double annuelle = (a.moyenne + b.moyenne) / 2;
        ((TextView) findViewById(R.id.tv_annuel)).setText("ANNUAL SUMMARY"
                + "\nSemester 1 Average: " + texte2(a.moyenne)
                + "\nSemester 2 Average: " + texte2(b.moyenne)
                + "\nAnnual Average: " + texte2(annuelle)
                + "\nTotal Credits: " + (a.credits + b.credits)
                + (a.complet && b.complet ? "\nResult: " + CalculateurMoyenne.resultat(
                annuelle, a.eliminatoire || b.eliminatoire) : ""));
    }

    private Bilan bilan(List<LigneUnite> unites) {
        Bilan bilan = new Bilan();
        bilan.complet = !unites.isEmpty();
        List<Double> toutes = new ArrayList<>();
        List<Integer> coefs = new ArrayList<>();

        for (LigneUnite u : unites) {
            List<Double> moyennes = new ArrayList<>();
            List<Integer> coefsUnite = new ArrayList<>();
            int creditsUnite = 0;
            for (LigneModule m : u.modules) {
                Map<String, Double> notes = new LinkedHashMap<>();
                for (Map.Entry<String, EditText> c : m.champs.entrySet()) {
                    Double note = lire(c.getValue());
                    if (note == null) bilan.complet = false;
                    if (CalculateurMoyenne.estEliminatoire(note)) bilan.eliminatoire = true;
                    notes.put(c.getKey(), note);
                }
                double moy = CalculateurMoyenne.moyenneModule(notes);
                int obtenus = Math.round(moy * 100) >= 1000 ? m.credits : 0;
                m.moyenne.setText(texte2(moy));
                m.obtenus.setText(String.valueOf(obtenus));
                moyennes.add(moy);
                coefsUnite.add(m.coef);
                creditsUnite += obtenus;
            }
            u.moyenne.setText(texte2(
                    CalculateurMoyenne.moyennePonderee(moyennes, coefsUnite)));
            u.obtenus.setText(String.valueOf(creditsUnite));
            toutes.addAll(moyennes);
            coefs.addAll(coefsUnite);
            bilan.credits += creditsUnite;
        }
        bilan.moyenne = CalculateurMoyenne.moyennePonderee(toutes, coefs);
        return bilan;
    }

    private Double lire(EditText champ) {
        String s = champ.getText().toString().trim().replace(',', '.');
        if (s.isEmpty()) return null;
        try {
            double n = Double.parseDouble(s);
            if (CalculateurMoyenne.noteValide(n)) return n;
        } catch (NumberFormatException ignored) {
        }
        champ.setError("0 to 20");
        return null;
    }

    private String texte2(double n) {
        return String.format(Locale.US, "%.2f", n);
    }

    private void confirmer() {
        new AlertDialog.Builder(this)
                .setTitle("Delete all grades of semester " + semestre + "?")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Delete", (d, w) -> {
                    for (LigneUnite u : semestre == 1 ? s1 : s2)
                        for (LigneModule m : u.modules)
                            for (EditText c : m.champs.values()) c.setText("");
                    sauvegarder();
                })
                .show();
    }

    private void colorer(TextView bouton, boolean choisi) {
        bouton.setBackgroundColor(choisi ? 0xFF4A6FA5 : 0xFFFFFFFF);
        bouton.setTextColor(choisi ? 0xFFFFFFFF : 0xFF4A6FA5);
    }

    private void remplir(LinearLayout table, List<LigneUnite> unites,
                         List<Tables.LigneCatalogue> lignes) {
        String[] entete = {"Module", "Coef", "Cred", "Grades", "Avg", "Cred"};
        LinearLayout haut = nouvelleLigne(table);
        for (int i = 0; i < 6; i++)
            ajouter(haut, texte(table, entete[i], 0xFF4A6FA5, 0xFFFFFFFF), i);

        int i = 0;
        while (i < lignes.size()) {
            Tables.LigneCatalogue premiere = lignes.get(i);
            LigneUnite unite = new LigneUnite();
            int coefs = 0, credits = 0;

            while (i < lignes.size() && lignes.get(i).uniteId == premiere.uniteId) {
                Tables.LigneCatalogue l = lignes.get(i);
                LigneModule m = new LigneModule();
                m.coef = l.coefficient;
                m.credits = l.credits;
                Cellules c = rangee(table, l.module, m.coef, m.credits, 0xFFFFFFFF);
                m.moyenne = c.moyenne;
                m.obtenus = c.obtenus;
                while (i < lignes.size() && lignes.get(i).moduleId == l.moduleId) {
                    Tables.LigneCatalogue e = lignes.get(i++);
                    EditText champ = champ(table, e.type);
                    m.champs.put(e.type, champ);
                    m.ids.put(e.type, e.evaluationId);
                    c.notes.addView(champ);
                }
                unite.modules.add(m);
                coefs += m.coef;
                credits += m.credits;
            }
            Cellules total = rangee(table, premiere.unite, coefs, credits, 0xFFDCE5F2);
            unite.moyenne = total.moyenne;
            unite.obtenus = total.obtenus;
            unites.add(unite);
        }
    }

    private Cellules rangee(LinearLayout table, String nom, int coef, int credits, int fond) {
        LinearLayout ligne = nouvelleLigne(table);
        ajouter(ligne, texte(table, nom, fond, 0xFF222222), 0);
        ajouter(ligne, texte(table, String.valueOf(coef), fond, 0xFF222222), 1);
        ajouter(ligne, texte(table, String.valueOf(credits), fond, 0xFF222222), 2);

        Cellules c = new Cellules();
        c.notes = new LinearLayout(table.getContext());
        c.notes.setOrientation(LinearLayout.VERTICAL);
        c.notes.setGravity(Gravity.CENTER);
        c.notes.setBackgroundColor(fond);
        c.moyenne = texte(table, "0.00", fond, 0xFF222222);
        c.obtenus = texte(table, "0", fond, 0xFF222222);
        ajouter(ligne, c.notes, 3);
        ajouter(ligne, c.moyenne, 4);
        ajouter(ligne, c.obtenus, 5);
        return c;
    }

    private LinearLayout nouvelleLigne(LinearLayout table) {
        LinearLayout ligne = new LinearLayout(table.getContext());
        ligne.setBaselineAligned(false);
        ligne.setBackgroundColor(0xFFBBBBBB);
        table.addView(ligne);
        return ligne;
    }

    private void ajouter(LinearLayout ligne, View cellule, int colonne) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, -1, largeurs[colonne]);
        p.setMargins(1, 1, 1, 1);
        ligne.addView(cellule, p);
    }

    private TextView texte(LinearLayout table, String valeur, int fond, int couleur) {
        TextView t = new TextView(table.getContext());
        t.setText(valeur);
        t.setTextSize(11);
        t.setGravity(Gravity.CENTER);
        t.setPadding(4, 16, 4, 16);
        t.setBackgroundColor(fond);
        t.setTextColor(couleur);
        return t;
    }

    private EditText champ(LinearLayout table, String nom) {
        EditText e = new EditText(table.getContext());
        e.setHint(nom);
        e.setTextSize(12);
        e.setGravity(Gravity.CENTER);
        e.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        GradientDrawable cadre = new GradientDrawable();
        cadre.setStroke(2, 0xFF4A6FA5);
        cadre.setCornerRadius(10);
        e.setBackground(cadre);
        e.setPadding(4, 16, 4, 16);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(6, 6, 6, 6);
        e.setLayoutParams(p);
        e.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            public void onTextChanged(CharSequence s, int a, int b, int c) {}
            public void afterTextChanged(Editable s) { calculer(); }
        });
        return e;
    }
}