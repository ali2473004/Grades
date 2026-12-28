package com.g3.grades.controller;

import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.R;

public class ProgrammeActivity extends AppCompatActivity {
    // Module, Coef, Credits, Grades, Average, Earned credits
    private final float[] largeurs = {3f, 1f, 1f, 2.2f, 1.4f, 1f};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_programme);

        String titre = getIntent().getStringExtra("titre");
        if (titre != null) ((TextView) findViewById(R.id.tv_titre)).setText(titre);
        findViewById(R.id.btn_retour).setOnClickListener(v -> finish());

        // {name, coef, credits, boxes}; no boxes = unit total
        remplir(findViewById(R.id.table_s1), new String[][]{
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
        remplir(findViewById(R.id.table_s2), new String[][]{
                {"Analyse 2", "4", "6", "TD,Exam"},
                {"Algèbre 2", "2", "4", "TD,Exam"},
                {"UE Fondamentale 1", "6", "10", ""},
                {"Algorithmique et structure de données 2", "4", "6", "TP,TD,Exam"},
                {"Structure machine 2", "2", "4", "TD,Exam"},
                {"UE Fondamentale 2", "6", "10", ""}});

        findViewById(R.id.btn_s1).setOnClickListener(v -> afficher(1));
        findViewById(R.id.btn_s2).setOnClickListener(v -> afficher(2));
        afficher(1);
    }

    private void afficher(int semestre) {
        findViewById(R.id.table_s1).setVisibility(semestre == 1 ? View.VISIBLE : View.GONE);
        findViewById(R.id.table_s2).setVisibility(semestre == 2 ? View.VISIBLE : View.GONE);
        colorer(findViewById(R.id.btn_s1), semestre == 1);
        colorer(findViewById(R.id.btn_s2), semestre == 2);
        ((TextView) findViewById(R.id.tv_resume)).setText("SEMESTER " + semestre
                + " SUMMARY\nSemester Average: 0.00\nTotal Credits: 0");
    }

    private void colorer(TextView bouton, boolean choisi) {
        bouton.setBackgroundColor(choisi ? 0xFF4A6FA5 : 0xFFFFFFFF);
        bouton.setTextColor(choisi ? 0xFFFFFFFF : 0xFF4A6FA5);
    }

    private void remplir(LinearLayout table, String[][] lignes) {
        String[] entete = {"Module", "Coef", "Cred", "Grades", "Avg", "Cred"};
        LinearLayout haut = nouvelleLigne(table);
        for (int i = 0; i < 6; i++)
            ajouter(haut, texte(table, entete[i], 0xFF4A6FA5, 0xFFFFFFFF), i);

        for (String[] l : lignes) {
            boolean unite = l[3].isEmpty();
            int fond = unite ? 0xFFDCE5F2 : 0xFFFFFFFF;
            LinearLayout ligne = nouvelleLigne(table);
            for (int i = 0; i < 3; i++)
                ajouter(ligne, texte(table, l[i], fond, 0xFF222222), i);

            LinearLayout notes = new LinearLayout(table.getContext());
            notes.setOrientation(LinearLayout.VERTICAL);
            notes.setGravity(Gravity.CENTER);
            notes.setBackgroundColor(fond);
            if (!unite)
                for (String nom : l[3].split(",")) notes.addView(champ(table, nom));
            ajouter(ligne, notes, 3);

            ajouter(ligne, texte(table, "0.00", fond, 0xFF222222), 4);
            ajouter(ligne, texte(table, "0", fond, 0xFF222222), 5);
        }
    }

    private LinearLayout nouvelleLigne(LinearLayout table) {
        LinearLayout ligne = new LinearLayout(table.getContext());
        ligne.setBaselineAligned(false);
        ligne.setBackgroundColor(0xFFBBBBBB);   // shows as borders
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
        return e;
    }
}