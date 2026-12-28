package com.g3.grades.controller;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.R;
import com.g3.grades.model.Validation;
import java.util.*;

public class SignUpActivity extends AppCompatActivity {
    // example data, later from the database
    private final Map<String, String[]> niveaux = new LinkedHashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);
        findViewById(R.id.btn_retour).setOnClickListener(v -> finish());
        findViewById(R.id.tv_sign_in).setOnClickListener(v -> {
            startActivity(new Intent(this, SignInActivity.class));
            finish();
        });

        String[] licence = {"Select Level", "Licence 1", "Licence 2", "Licence 3"};
        niveaux.put("Informatique", licence);
        niveaux.put("Mathématiques", licence);
        niveaux.put("Sciences de la Matière", licence);
        niveaux.put("Intelligence Artificielle",
                new String[]{"Select Level", "Master 1", "Master 2"});

        findViewById(R.id.sp_specialite).setOnClickListener(v -> choisirSpecialite());
        montrerNiveaux("");

        // current and next academic year
        Calendar date = Calendar.getInstance();
        int annee = date.get(Calendar.YEAR);
        if (date.get(Calendar.MONTH) < Calendar.SEPTEMBER) annee--;
        remplir(R.id.sp_annee, "Select Year",
                annee + "-" + (annee + 1), (annee + 1) + "-" + (annee + 2));

        findViewById(R.id.btn_creer).setOnClickListener(v -> verifier());
    }

    private void verifier() {
        EditText nom = findViewById(R.id.et_nom);
        EditText email = findViewById(R.id.et_email);
        EditText mdp = findViewById(R.id.et_mot_de_passe);
        EditText confirmation = findViewById(R.id.et_confirmation);
        EditText tel = findViewById(R.id.et_telephone);
        Spinner niveau = findViewById(R.id.sp_niveau);
        Spinner annee = findViewById(R.id.sp_annee);

        if (!Validation.nomValide(nom.getText().toString().trim())) {
            erreur(nom, "Enter your full name");
        } else if (!Validation.emailValide(email.getText().toString().trim())) {
            erreur(email, "Invalid email");
        } else if (!Validation.motDePasseValide(mdp.getText())) {
            erreur(mdp, "8 to 64 characters");
        } else if (!TextUtils.equals(mdp.getText(), confirmation.getText())) {
            erreur(confirmation, "Passwords do not match");
        } else if (!niveau.isEnabled() || niveau.getSelectedItemPosition() == 0) {
            message("Choose your speciality and level");
        } else if (annee.getSelectedItemPosition() == 0) {
            message("Choose the academic year");
        } else if (!Validation.telephoneValide(tel.getText().toString().trim())) {
            erreur(tel, "Invalid phone number");
        } else {
            message("All correct. Saving comes with the database");
        }
    }

    private void erreur(EditText champ, String texte) {
        champ.setError(texte);
        champ.requestFocus();
    }

    private void message(String texte) {
        Toast.makeText(this, texte, Toast.LENGTH_SHORT).show();
    }

    // window with the search bar above the list
    private void choisirSpecialite() {
        LinearLayout contenu = new LinearLayout(this);
        contenu.setOrientation(LinearLayout.VERTICAL);
        contenu.setPadding(40, 0, 40, 0);

        EditText recherche = new EditText(this);
        recherche.setHint("Search...");
        recherche.setSingleLine();

        ListView liste = new ListView(this);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, new ArrayList<>(niveaux.keySet()));
        liste.setAdapter(adapter);

        contenu.addView(recherche);
        contenu.addView(liste);

        AlertDialog fenetre = new AlertDialog.Builder(this)
                .setTitle("Select Speciality")
                .setView(contenu)
                .show();

        recherche.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            public void onTextChanged(CharSequence s, int a, int b, int c) {
                adapter.getFilter().filter(s);
            }
            public void afterTextChanged(Editable s) {}
        });

        liste.setOnItemClickListener((parent, view, position, id) -> {
            String choisi = adapter.getItem(position);
            ((TextView) findViewById(R.id.sp_specialite)).setText(choisi + "  ▾");
            montrerNiveaux(choisi);
            fenetre.dismiss();
        });
    }

    private void montrerNiveaux(String specialite) {
        String[] choix = niveaux.get(specialite);
        findViewById(R.id.sp_niveau).setEnabled(choix != null);
        if (choix == null) choix = new String[]{"Choose a speciality first"};
        remplir(R.id.sp_niveau, choix);
    }

    private void remplir(int id, String... choix) {
        Spinner liste = findViewById(id);
        liste.setAdapter(new ArrayAdapter<>(liste.getContext(),
                android.R.layout.simple_spinner_dropdown_item, choix));
    }
}