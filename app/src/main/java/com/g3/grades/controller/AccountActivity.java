package com.g3.grades.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.R;

public class AccountActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account);

        // highlight MY ACCOUNT
        ViewGroup onglet = findViewById(R.id.tab_account);
        ((TextView) onglet.getChildAt(1)).setTextColor(0xFF4A6FA5);
        ((TextView) findViewById(R.id.tv_tab_specialites)).setTextColor(0xFF222222);

        findViewById(R.id.tab_specialites).setOnClickListener(v -> finish());
        findViewById(R.id.tab_favoris).setOnClickListener(v -> ouvrir(FavorisActivity.class));
        findViewById(R.id.tab_proposer).setOnClickListener(v -> ouvrir(ProposerActivity.class));

        findViewById(R.id.btn_alertes).setOnClickListener(v -> {
            findViewById(R.id.tv_point).setVisibility(View.GONE);   // read
            new AlertDialog.Builder(this)
                    .setTitle("Alerts")
                    .setMessage("New speciality added: Intelligence Artificielle")
                    .setPositiveButton("OK", null)
                    .show();
        });

        findViewById(R.id.btn_profil).setOnClickListener(v ->
                startActivity(new Intent(this, EditProfileActivity.class)));
        findViewById(R.id.btn_reglages).setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class)));
        findViewById(R.id.bloc_dossiers).setOnClickListener(v ->
                message("Editing comes with the database"));
        findViewById(R.id.btn_deconnexion).setOnClickListener(v -> finish());
    }

    private void ouvrir(Class<?> ecran) {
        startActivity(new Intent(this, ecran));
        finish();
    }

    private void message(String texte) {
        Toast.makeText(this, texte, Toast.LENGTH_SHORT).show();
    }
}