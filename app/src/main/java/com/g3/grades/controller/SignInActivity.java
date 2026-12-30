package com.g3.grades.controller;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.R;
import com.g3.grades.model.Comptes;
import java.util.Locale;

public class SignInActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);
        findViewById(R.id.btn_retour).setOnClickListener(v -> finish());
        findViewById(R.id.tv_sign_up).setOnClickListener(v -> {
            startActivity(new Intent(this, SignUpActivity.class));
            finish();
        });
        findViewById(R.id.tv_oublie).setOnClickListener(v -> message("Not available yet"));

        findViewById(R.id.btn_connexion).setOnClickListener(v -> {
            EditText email = findViewById(R.id.et_email);
            Editable saisie = ((EditText) findViewById(R.id.et_mot_de_passe)).getText();
            char[] secret = new char[saisie.length()];
            saisie.getChars(0, saisie.length(), secret, 0);

            String adresse = email.getText().toString().trim().toLowerCase(Locale.ROOT);
            if (Comptes.connecter(this, adresse, secret)) {
                startActivity(new Intent(this, AccountActivity.class));
                finish();
            } else {
                message("Wrong email or password");
            }
        });
    }

    private void message(String texte) {
        Toast.makeText(this, texte, Toast.LENGTH_SHORT).show();
    }
}