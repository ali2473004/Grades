package com.g3.grades.controller;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.R;
import com.g3.grades.model.*;
import java.util.Locale;

public class SignUpActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);
        new ChoixAcademique(this);
        findViewById(R.id.btn_retour).setOnClickListener(v -> finish());
        findViewById(R.id.tv_sign_in).setOnClickListener(v -> {
            startActivity(new Intent(this, SignInActivity.class));
            finish();
        });
        findViewById(R.id.btn_creer).setOnClickListener(v -> creer());
    }

    private void creer() {
        EditText nom = findViewById(R.id.et_nom);
        EditText email = findViewById(R.id.et_email);
        EditText mdp = findViewById(R.id.et_mot_de_passe);
        EditText confirmation = findViewById(R.id.et_confirmation);
        EditText tel = findViewById(R.id.et_telephone);
        Spinner niveau = findViewById(R.id.sp_niveau);

        Tables.Etudiant e = new Tables.Etudiant();
        e.nom = nom.getText().toString().trim();
        e.email = email.getText().toString().trim().toLowerCase(Locale.ROOT);
        e.telephone = tel.getText().toString().trim();

        if (!Validation.nomValide(e.nom)) {
            nom.setError("Enter your full name");
        } else if (!Validation.emailValide(e.email)) {
            email.setError("Invalid email");
        } else if (!Validation.motDePasseValide(mdp.getText())) {
            mdp.setError("8 to 64 characters");
        } else if (!TextUtils.equals(mdp.getText(), confirmation.getText())) {
            confirmation.setError("Passwords do not match");
        } else if (niveau.getSelectedItemPosition() <= 0) {
            message("Choose your speciality and level");
        } else if (!Validation.telephoneValide(e.telephone)) {
            tel.setError("Invalid phone number");
        } else {
            e.specialite = ((TextView) findViewById(R.id.sp_specialite))
                    .getText().toString().replace("▾", "").trim();
            e.niveau = niveau.getSelectedItem().toString();
            e.annee = ((Spinner) findViewById(R.id.sp_annee)).getSelectedItem().toString();

            Editable saisie = mdp.getText();
            char[] secret = new char[saisie.length()];
            saisie.getChars(0, saisie.length(), secret, 0);

            if (Comptes.creer(this, e, secret)) {
                startActivity(new Intent(this, AccountActivity.class));
                finish();
            } else {
                email.setError("This email already has an account");
            }
        }
    }

    private void message(String texte) {
        Toast.makeText(this, texte, Toast.LENGTH_SHORT).show();
    }
}