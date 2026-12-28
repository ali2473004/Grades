package com.g3.grades.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.R;
import com.g3.grades.model.Validation;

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
            EditText mdp = findViewById(R.id.et_mot_de_passe);

            if (!Validation.emailValide(email.getText().toString().trim())) {
                email.setError("Invalid email");
                email.requestFocus();
            } else if (mdp.length() == 0) {
                mdp.setError("Enter your password");
                mdp.requestFocus();
            } else {
                message("Accounts come with the database");
            }
        });
    }

    private void message(String texte) {
        Toast.makeText(this, texte, Toast.LENGTH_SHORT).show();
    }
}