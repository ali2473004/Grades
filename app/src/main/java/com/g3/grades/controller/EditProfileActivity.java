package com.g3.grades.controller;

import android.os.Bundle;
import android.widget.*;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.R;
import com.g3.grades.model.Validation;

public class EditProfileActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);
        findViewById(R.id.btn_retour).setOnClickListener(v -> finish());

        ChoixAcademique choix = new ChoixAcademique(this);
        choix.choisir("Informatique");
        ((Spinner) findViewById(R.id.sp_niveau)).setSelection(3);   // Licence 3

        ActivityResultLauncher<String> galerie = registerForActivityResult(
                new ActivityResultContracts.GetContent(), image -> {
                    if (image != null)
                        ((ImageView) findViewById(R.id.iv_photo)).setImageURI(image);
                });
        findViewById(R.id.btn_photo).setOnClickListener(v -> galerie.launch("image/*"));

        findViewById(R.id.btn_enregistrer).setOnClickListener(v -> verifier());
    }

    private void verifier() {
        EditText nom = findViewById(R.id.et_nom);
        EditText email = findViewById(R.id.et_email);
        EditText tel = findViewById(R.id.et_telephone);
        Spinner niveau = findViewById(R.id.sp_niveau);

        if (!Validation.nomValide(nom.getText().toString().trim())) {
            nom.setError("Enter your full name");
        } else if (!Validation.emailValide(email.getText().toString().trim())) {
            email.setError("Invalid email");
        } else if (!Validation.telephoneValide(tel.getText().toString().trim())) {
            tel.setError("Invalid phone number");
        } else if (niveau.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Choose your level", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "All correct. Saving comes with the database",
                    Toast.LENGTH_SHORT).show();
        }
    }
}