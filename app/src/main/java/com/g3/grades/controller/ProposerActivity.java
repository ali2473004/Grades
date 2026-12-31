package com.g3.grades.controller;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.R;

public class ProposerActivity extends AppCompatActivity {
    private static final String EMAIL_EQUIPE = "alialisasa086@gmail.com";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_proposer);

        ((TextView) findViewById(R.id.tv_tab_proposer)).setTextColor(0xFF4A6FA5);
        ((TextView) findViewById(R.id.tv_tab_specialites)).setTextColor(0xFF222222);
        findViewById(R.id.tab_specialites).setOnClickListener(v -> finish());
        findViewById(R.id.tab_favoris).setOnClickListener(v -> {
            startActivity(new Intent(this, FavorisActivity.class));
            finish();
        });

        Spinner type = findViewById(R.id.sp_type);
        type.setAdapter(new ArrayAdapter<>(type.getContext(),
                android.R.layout.simple_spinner_dropdown_item, new String[]{
                "Select a category", "Incorrect academic information",
                "Incorrect calculation", "Application error",
                "Missing speciality or module", "Suggestion", "Other"}));

        findViewById(R.id.btn_envoyer).setOnClickListener(v -> envoyer());
    }

    private void envoyer() {
        Spinner type = findViewById(R.id.sp_type);
        EditText programme = findViewById(R.id.et_programme);
        EditText description = findViewById(R.id.et_description);
        String texte = description.getText().toString().trim();

        if (type.getSelectedItemPosition() == 0) {
            message("Choose a category");
        } else if (texte.isEmpty()) {
            description.setError("Describe the problem");
            description.requestFocus();
        } else {
            String sujet = "Grades: " + type.getSelectedItem();
            String corps = "Programme: " + programme.getText() + "\n\n" + texte;
            Uri lien = Uri.parse("mailto:" + EMAIL_EQUIPE
                    + "?subject=" + Uri.encode(sujet) + "&body=" + Uri.encode(corps));
            try {
                startActivity(new Intent(Intent.ACTION_SENDTO, lien));
                message("Press Send in your email app");
            } catch (ActivityNotFoundException e) {
                message("No email app found");
            }
        }
    }

    private void message(String texte) {
        Toast.makeText(this, texte, Toast.LENGTH_LONG).show();
    }
}