package com.g3.grades.controller;

import android.app.Activity;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import com.g3.grades.R;
import java.util.*;

class ChoixAcademique {
    private final Activity ecran;
    // example data, later from the database
    private final Map<String, String[]> niveaux = new LinkedHashMap<>();

    ChoixAcademique(Activity ecran) {
        this.ecran = ecran;
        String[] licence = {"Select Level", "Licence 1", "Licence 2", "Licence 3"};
        niveaux.put("Informatique", licence);
        niveaux.put("Mathématiques", licence);
        niveaux.put("Sciences de la Matière", licence);
        niveaux.put("Intelligence Artificielle",
                new String[]{"Select Level", "Master 1", "Master 2"});

        ecran.findViewById(R.id.sp_specialite).setOnClickListener(v -> chercher());

        Calendar date = Calendar.getInstance();
        int annee = date.get(Calendar.YEAR);
        if (date.get(Calendar.MONTH) < Calendar.SEPTEMBER) annee--;
        remplir(R.id.sp_annee, annee + "-" + (annee + 1), (annee + 1) + "-" + (annee + 2));
    }

    void choisir(String specialite) {
        ((TextView) ecran.findViewById(R.id.sp_specialite)).setText(specialite + "  ▾");
        remplir(R.id.sp_niveau, niveaux.get(specialite));
    }

    private void chercher() {
        LinearLayout contenu = new LinearLayout(ecran);
        contenu.setOrientation(LinearLayout.VERTICAL);
        contenu.setPadding(40, 0, 40, 0);
        EditText recherche = new EditText(ecran);
        recherche.setHint("Search...");
        recherche.setSingleLine();
        ListView liste = new ListView(ecran);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(ecran,
                android.R.layout.simple_list_item_1, new ArrayList<>(niveaux.keySet()));
        liste.setAdapter(adapter);
        contenu.addView(recherche);
        contenu.addView(liste);

        AlertDialog fenetre = new AlertDialog.Builder(ecran)
                .setTitle("Select Speciality").setView(contenu).show();

        recherche.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            public void onTextChanged(CharSequence s, int a, int b, int c) {
                adapter.getFilter().filter(s);
            }
            public void afterTextChanged(Editable s) {}
        });
        liste.setOnItemClickListener((parent, view, position, id) -> {
            choisir(adapter.getItem(position));
            fenetre.dismiss();
        });
    }

    private void remplir(int id, String... choix) {
        Spinner liste = ecran.findViewById(id);
        liste.setAdapter(new ArrayAdapter<>(ecran,
                android.R.layout.simple_spinner_dropdown_item, choix));
    }
}