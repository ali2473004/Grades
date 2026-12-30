package com.g3.grades.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.R;
import com.g3.grades.model.*;
import java.util.Locale;

public class EditProfileActivity extends AppCompatActivity {
    private Tables.Etudiant etudiant;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);
        findViewById(R.id.btn_retour).setOnClickListener(v -> finish());

        etudiant = Comptes.actuel(this);
        if (etudiant == null) {
            finish();
            return;
        }

        // show what is saved
        ((EditText) findViewById(R.id.et_nom)).setText(etudiant.nom);
        ((EditText) findViewById(R.id.et_email)).setText(etudiant.email);
        ((EditText) findViewById(R.id.et_telephone)).setText(etudiant.telephone);
        new ChoixAcademique(this).choisir(etudiant.specialite);
        selectionner(R.id.sp_niveau, etudiant.niveau);
        selectionner(R.id.sp_annee, etudiant.annee);

        ActivityResultLauncher<String> galerie = registerForActivityResult(
                new ActivityResultContracts.GetContent(), image -> {
                    if (image != null)
                        ((ImageView) findViewById(R.id.iv_photo)).setImageURI(image);
                });
        findViewById(R.id.btn_photo).setOnClickListener(v -> galerie.launch("image/*"));
        findViewById(R.id.btn_enregistrer).setOnClickListener(v -> enregistrer());
    }

    private void selectionner(int id, String valeur) {
        Spinner liste = findViewById(id);
        for (int i = 0; i < liste.getCount(); i++) {
            if (liste.getItemAtPosition(i).toString().equals(valeur)) liste.setSelection(i);
        }
    }

    private void enregistrer() {
        EditText champNom = findViewById(R.id.et_nom);
        EditText champEmail = findViewById(R.id.et_email);
        EditText champTel = findViewById(R.id.et_telephone);
        Spinner niveau = findViewById(R.id.sp_niveau);

        String nom = champNom.getText().toString().trim();
        String email = champEmail.getText().toString().trim().toLowerCase(Locale.ROOT);
        String tel = champTel.getText().toString().trim();
        CompteDao dao = AppDatabase.get(this).compteDao();
        Tables.Etudiant autre = dao.parEmail(email);

        if (!Validation.nomValide(nom)) {
            champNom.setError("Enter your full name");
        } else if (!Validation.emailValide(email)) {
            champEmail.setError("Invalid email");
        } else if (autre != null && autre.id != etudiant.id) {
            champEmail.setError("This email already has an account");
        } else if (!Validation.telephoneValide(tel)) {
            champTel.setError("Invalid phone number");
        } else if (niveau.getSelectedItemPosition() <= 0) {
            Toast.makeText(this, "Choose your level", Toast.LENGTH_SHORT).show();
        } else {
            etudiant.nom = nom;
            etudiant.email = email;
            etudiant.telephone = tel;
            etudiant.specialite = ((TextView) findViewById(R.id.sp_specialite))
                    .getText().toString().replace("▾", "").trim();
            etudiant.niveau = niveau.getSelectedItem().toString();
            etudiant.annee = ((Spinner) findViewById(R.id.sp_annee))
                    .getSelectedItem().toString();
            dao.modifier(etudiant);
            Toast.makeText(this, "Profile saved", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, AccountActivity.class)
                    .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP));
            finish();
        }
    }
}