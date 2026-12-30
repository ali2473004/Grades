package com.g3.grades.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.R;
import com.g3.grades.model.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class AccountActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account);

        ViewGroup onglet = findViewById(R.id.tab_account);
        ((TextView) onglet.getChildAt(1)).setTextColor(0xFF4A6FA5);
        ((TextView) findViewById(R.id.tv_tab_specialites)).setTextColor(0xFF222222);

        findViewById(R.id.tab_specialites).setOnClickListener(v -> finish());
        findViewById(R.id.tab_favoris).setOnClickListener(v -> ouvrir(FavorisActivity.class));
        findViewById(R.id.tab_proposer).setOnClickListener(v -> ouvrir(ProposerActivity.class));

        findViewById(R.id.btn_alertes).setOnClickListener(v -> montrerAlertes());
        findViewById(R.id.btn_profil).setOnClickListener(v ->
                startActivity(new Intent(this, EditProfileActivity.class)));
        findViewById(R.id.btn_reglages).setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class)));
        findViewById(R.id.bloc_dossiers).setOnClickListener(v -> choisirDossier());
        findViewById(R.id.btn_deconnexion).setOnClickListener(v -> {
            Comptes.deconnecter(this);
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        Tables.Etudiant e = Comptes.actuel(this);
        if (e == null) {
            finish();
            return;
        }
        ((TextView) findViewById(R.id.tv_identite)).setText(e.nom + "\n" + e.email);
        findViewById(R.id.tv_point).setVisibility(
                Alertes.nouvelles(this, e.id, Alertes.generer(this, e))
                        ? View.VISIBLE : View.GONE);

        SuiviDao dao = AppDatabase.get(this).suiviDao();
        StringBuilder historique = new StringBuilder();
        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
        for (Tables.Historique h : dao.historique(e.id))
            historique.append(format.format(new Date(h.date)))
                    .append('\n').append(h.action).append("\n\n");

        StringBuilder dossiers = new StringBuilder();
        for (Tables.LigneDossier d : dao.dossiers(e.id))
            dossiers.append(d.annee).append('\n').append(d.programme).append(": ")
                    .append(d.termine ? String.format(Locale.US, "%.2f", d.moyenne)
                            : "in progress").append("\n\n");

        ViewGroup bloc = findViewById(R.id.bloc_dossiers);
        ViewGroup gauche = (ViewGroup) ((ViewGroup) bloc.getParent()).getChildAt(0);
        ((TextView) gauche.getChildAt(2)).setText(
                historique.length() == 0 ? "Nothing yet" : historique);
        ((TextView) bloc.getChildAt(2)).setText(
                dossiers.length() == 0 ? "Nothing yet" : dossiers);
    }

    private void montrerAlertes() {
        Tables.Etudiant e = Comptes.actuel(this);
        List<Alertes.Alerte> alertes = Alertes.generer(this, e);
        StringBuilder texte = new StringBuilder();
        for (Alertes.Alerte a : alertes) texte.append(a.texte()).append("\n\n");

        new AlertDialog.Builder(this)
                .setTitle("Alerts")
                .setMessage(texte.length() == 0 ? "No alerts" : texte)
                .setPositiveButton("OK", null)
                .show();
        Alertes.marquerLues(this, e.id, alertes);
        findViewById(R.id.tv_point).setVisibility(View.GONE);
    }

    private void choisirDossier() {
        Tables.Etudiant e = Comptes.actuel(this);
        List<Tables.LigneDossier> liste = AppDatabase.get(this).suiviDao().dossiers(e.id);
        if (liste.isEmpty()) {
            Toast.makeText(this, "Enter grades for your own programme first",
                    Toast.LENGTH_LONG).show();
            return;
        }
        String[] noms = new String[liste.size()];
        for (int i = 0; i < noms.length; i++) noms[i] = liste.get(i).programme;
        new AlertDialog.Builder(this)
                .setTitle("Edit which record?")
                .setItems(noms, (dialog, i) -> startActivity(
                        new Intent(this, ProgrammeActivity.class).putExtra("titre", noms[i])))
                .show();
    }

    private void ouvrir(Class<?> ecran) {
        startActivity(new Intent(this, ecran));
        finish();
    }
}