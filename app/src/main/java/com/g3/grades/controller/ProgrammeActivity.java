package com.g3.grades.controller;

import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.R;
import com.g3.grades.model.CalculateurMoyenne;
import java.util.*;

public class ProgrammeActivity extends AppCompatActivity {
    private final float[] largeurs = {3f, 1f, 1f, 2.2f, 1.4f, 1f};

    private static class LigneModule {
        int coef, credits;
        final Map<String, EditText> champs = new LinkedHashMap<>();
        TextView moyenne, obtenus;
    }
    private static class LigneUnite {
        final List<LigneModule> modules = new ArrayList<>();
        TextView moyenne, obtenus;
    }

    private final List<LigneUnite> s1 = new ArrayList<>();
    private final List<LigneUnite> s2 = new ArrayList<>();
    private int semestre = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_programme);

        String titre = getIntent().getStringExtra("titre");
        if (titre != null) ((TextView) findViewById(R.id.tv_titre)).setText(titre);
        findViewById(R.id.btn_retour).setOnClickListener(v -> finish());

        remplir(findViewById(R.id.table_s1), s1, new String[][]{
                {"Analyse 1", "4", "6", "TD,Exam"},
                {"Algèbre 1", "2", "4", "TD,Exam"},
                {"UE Fondamentale 1", "6", "10", ""},
                {"Algorithmique et structure de données 1", "5", "7", "TP,TD,Exam"},
                {"Structure machine 1", "3", "5", "TD,Exam"},
                {"UE Fondamentale 2", "8", "12", ""},
                {"Logiciels libres", "1", "2", "Exam"},
                {"UE Méthodologique", "1", "2", ""},
                {"Langue étrangère", "1", "2", "Exam"},
                {"UE Transversale", "1", "2", ""}});

        // example modules, to replace with the real ones
        remplir(findViewById(R.id.table_s2), s2, new String[][]{
                {"Analyse 2", "4", "6", "TD,Exam"},
                {"Algèbre 2", "2", "4", "TD,Exam"},
                {"UE Fondamentale 1", "6", "10", ""},
                {"Algorithmique et structure de données 2", "4", "6", "TP,TD,Exam"},
                {"Structure machine 2", "2", "4", "TD,Exam"},
                {"UE Fondamentale 2", "6", "10", ""}});

        findViewById(R.id.btn_s1).setOnClickListener(v -> afficher(1));
        findViewById(R.id.btn_s2).setOnClickListener(v -> afficher(2));
        findViewById(R.id.btn_supprimer).setOnClickListener(v -> confirmer());
        afficher(1);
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
                + (a.complet && b.complet ? "\nResult: "
                + CalculateurMoyenne.resultat(annuelle, false) : ""));
    }

    private static class Bilan {
        double moyenne;
        int credits;
        boolean complet = true, eliminatoire = false;
    }

    // updates one semester table and returns its totals
    private Bilan bilan(List<LigneUnite> unites) {
        Bilan bilan = new Bilan();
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

    // empty or wrong input gives null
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
                })
                .show();
    }

    private void colorer(TextView bouton, boolean choisi) {
        bouton.setBackgroundColor(choisi ? 0xFF4A6FA5 : 0xFFFFFFFF);
        bouton.setTextColor(choisi ? 0xFFFFFFFF : 0xFF4A6FA5);
    }

    private void remplir(LinearLayout table, List<LigneUnite> unites, String[][] lignes) {
        String[] entete = {"Module", "Coef", "Cred", "Grades", "Avg", "Cred"};
        LinearLayout haut = nouvelleLigne(table);
        for (int i = 0; i < 6; i++)
            ajouter(haut, texte(table, entete[i], 0xFF4A6FA5, 0xFFFFFFFF), i);

        LigneUnite unite = new LigneUnite();
        for (String[] l : lignes) {
            boolean total = l[3].isEmpty();
            int fond = total ? 0xFFDCE5F2 : 0xFFFFFFFF;
            LinearLayout ligne = nouvelleLigne(table);
            for (int i = 0; i < 3; i++)
                ajouter(ligne, texte(table, l[i], fond, 0xFF222222), i);

            LinearLayout cases = new LinearLayout(table.getContext());
            cases.setOrientation(LinearLayout.VERTICAL);
            cases.setGravity(Gravity.CENTER);
            cases.setBackgroundColor(fond);
            ajouter(ligne, cases, 3);

            TextView moyenne = texte(table, "0.00", fond, 0xFF222222);
            TextView obtenus = texte(table, "0", fond, 0xFF222222);
            ajouter(ligne, moyenne, 4);
            ajouter(ligne, obtenus, 5);

            if (total) {
                unite.moyenne = moyenne;
                unite.obtenus = obtenus;
                unites.add(unite);
                unite = new LigneUnite();
            } else {
                LigneModule m = new LigneModule();
                m.coef = Integer.parseInt(l[1]);
                m.credits = Integer.parseInt(l[2]);
                m.moyenne = moyenne;
                m.obtenus = obtenus;
                for (String nom : l[3].split(",")) {
                    EditText c = champ(table, nom);
                    m.champs.put(nom, c);
                    cases.addView(c);
                }
                unite.modules.add(m);
            }
        }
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