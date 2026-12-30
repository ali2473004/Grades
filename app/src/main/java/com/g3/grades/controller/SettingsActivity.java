package com.g3.grades.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.MainActivity;
import com.g3.grades.R;
import com.g3.grades.model.Comptes;

public class SettingsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        findViewById(R.id.btn_retour).setOnClickListener(v -> finish());

        remplir(R.id.sp_langue, "English", "Français");
        remplir(R.id.sp_apparence, "Light", "Dark");

        findViewById(R.id.btn_supprimer_compte).setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle("Delete account?")
                        .setMessage("This cannot be undone.")
                        .setNegativeButton("Cancel", null)
                        .setPositiveButton("Delete", (dialog, which) -> {
                            Comptes.supprimer(this);
                            startActivity(new Intent(this, MainActivity.class)
                                    .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP));
                        })
                        .show());
    }

    private void remplir(int id, String... choix) {
        Spinner liste = findViewById(id);
        liste.setAdapter(new ArrayAdapter<>(liste.getContext(),
                android.R.layout.simple_spinner_dropdown_item, choix));
    }
}