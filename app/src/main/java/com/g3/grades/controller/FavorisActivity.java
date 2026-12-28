package com.g3.grades.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.R;
import com.g3.grades.model.Favoris;

public class FavorisActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favoris);

        ((TextView) findViewById(R.id.tv_tab_favoris)).setTextColor(0xFF4A6FA5);
        ((TextView) findViewById(R.id.tv_tab_specialites)).setTextColor(0xFF222222);
        findViewById(R.id.tab_specialites).setOnClickListener(v -> finish());
        findViewById(R.id.tab_proposer).setOnClickListener(v ->
                startActivity(new android.content.Intent(this,
                        com.g3.grades.controller.ProposerActivity.class)));
        for (String nom : Favoris.liste) ajouter(nom);
    }

    private void ajouter(String nom) {
        LinearLayout liste = findViewById(R.id.liste_favoris);
        LinearLayout ligne = new LinearLayout(liste.getContext());

        TextView titre = new TextView(liste.getContext());
        titre.setText("♥  " + nom);
        titre.setTextSize(16);
        titre.setPadding(40, 40, 40, 40);
        titre.setOnClickListener(v -> {
            Intent intent = new Intent(this, ProgrammeActivity.class);
            intent.putExtra("titre", nom);
            startActivity(intent);
        });

        TextView supprimer = new TextView(liste.getContext());
        supprimer.setText("✕");
        supprimer.setTextColor(0xFF4A6FA5);
        supprimer.setPadding(40, 40, 40, 40);
        supprimer.setOnClickListener(v -> {
            Favoris.liste.remove(nom);
            liste.removeView(ligne);
        });

        ligne.addView(titre, new LinearLayout.LayoutParams(0, -2, 1));
        ligne.addView(supprimer);
        liste.addView(ligne);
    }
}