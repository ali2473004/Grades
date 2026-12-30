package com.g3.grades.controller;

import android.app.Activity;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import com.g3.grades.R;
import com.g3.grades.model.AppDatabase;
import com.g3.grades.model.CatalogueDao;
import java.util.*;

class ChoixAcademique {
    private final Activity ecran;
    private final CatalogueDao dao;

    ChoixAcademique(Activity ecran) {
        this.ecran = ecran;
        dao = AppDatabase.get(ecran).catalogueDao();
        ecran.findViewById(R.id.sp_specialite).setOnClickListener(v -> chercher());
        ecran.findViewById(R.id.sp_niveau).setEnabled(false);
        remplir(R.id.sp_niveau, "Choose a speciality first");

        Calendar date = Calendar.getInstance();
        int annee = date.get(Calendar.YEAR);
        if (date.get(Calendar.MONTH) < Calendar.SEPTEMBER) annee--;
        remplir(R.id.sp_annee, annee + "-" + (annee + 1), (annee + 1) + "-" + (annee + 2));
    }

    void choisir(String specialite) {
        ((TextView) ecran.findViewById(R.id.sp_specialite)).setText(specialite + "  ▾");
        List<String> niveaux = new ArrayList<>(dao.niveaux(specialite));
        niveaux.add(0, "Select Level");
        ecran.findViewById(R.id.sp_niveau).setEnabled(true);
        remplir(R.id.sp_niveau, niveaux.toArray(new String[0]));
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
                android.R.layout.simple_list_item_1, new ArrayList<>(dao.specialites()));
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