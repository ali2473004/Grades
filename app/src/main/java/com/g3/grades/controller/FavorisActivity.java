package com.g3.grades.controller;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.R;
import com.g3.grades.model.*;

public class FavorisActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favoris);

        ((TextView) findViewById(R.id.tv_tab_favoris)).setTextColor(0xFF4A6FA5);
        ((TextView) findViewById(R.id.tv_tab_specialites)).setTextColor(0xFF222222);
        findViewById(R.id.tab_specialites).setOnClickListener(v -> finish());
        findViewById(R.id.tab_proposer).setOnClickListener(v ->
                startActivity(new Intent(this, ProposerActivity.class)));

        AppDatabase.get(this);
        afficher("");

        EditText recherche = findViewById(R.id.et_recherche_favoris);
        recherche.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            public void onTextChanged(CharSequence s, int a, int b, int c) {}
            public void afterTextChanged(Editable s) {
                afficher(s.toString());
            }
        });
    }

    private void afficher(String cherche) {
        LinearLayout liste = findViewById(R.id.liste_favoris);
        liste.removeAllViews();
        for (String nom : Favoris.liste)
            if (Recherche.contient(nom, cherche)) ajouter(liste, nom);
    }

    private void ajouter(LinearLayout liste, String nom) {
        LinearLayout ligne = new LinearLayout(liste.getContext());

        TextView titre = new TextView(liste.getContext());
        titre.setText("♥  " + nom);
        titre.setTextSize(16);
        titre.setPadding(40, 40, 40, 40);
        titre.setOnClickListener(v -> startActivity(
                new Intent(this, ProgrammeActivity.class).putExtra("titre", nom)));

        TextView supprimer = new TextView(liste.getContext());
        supprimer.setText("✕");
        supprimer.setTextColor(0xFF4A6FA5);
        supprimer.setPadding(40, 40, 40, 40);
        supprimer.setOnClickListener(v -> {
            Favoris.basculer(this, nom);
            liste.removeView(ligne);
        });

        ligne.addView(titre, new LinearLayout.LayoutParams(0, -2, 1));
        ligne.addView(supprimer);
        liste.addView(ligne);
    }
}