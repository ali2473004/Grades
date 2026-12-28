package com.g3.grades;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.controller.FavorisActivity;
import com.g3.grades.controller.ProgrammeActivity;
import com.g3.grades.controller.SignInActivity;
import com.g3.grades.controller.SignUpActivity;
import com.g3.grades.model.Favoris;

public class MainActivity extends AppCompatActivity {
    private final String[] programmes = {
            "Informatique Licence 1", "Informatique Licence 2",
            "Informatique Licence 3", "Mathématiques Licence 1",
            "Mathématiques Licence 2", "Sciences de la Matière"};
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.tab_favoris).setOnClickListener(v -> ouvrir(FavorisActivity.class));
        findViewById(R.id.btn_sign_up).setOnClickListener(v -> ouvrir(SignUpActivity.class));
        findViewById(R.id.btn_sign_in).setOnClickListener(v -> ouvrir(SignInActivity.class));
        findViewById(R.id.tab_proposer).setOnClickListener(v ->
                startActivity(new android.content.Intent(this,
                        com.g3.grades.controller.ProposerActivity.class)));
        // temporary, until sign in works
        findViewById(R.id.tab_account).setOnLongClickListener(v -> {
            startActivity(new android.content.Intent(this,
                    com.g3.grades.controller.AccountActivity.class));
            return true;
        });
        ListView liste = findViewById(R.id.lv_programmes);
        adapter = new ArrayAdapter<>(liste.getContext(),
                android.R.layout.simple_list_item_1, programmes) {
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView,
                                @NonNull ViewGroup parent) {
                return creerLigne(programmes[position], parent);
            }
        };
        liste.setAdapter(adapter);

        liste.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, ProgrammeActivity.class);
            intent.putExtra("titre", programmes[position]);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {   // when you come back from Favoris
        super.onResume();
        adapter.notifyDataSetChanged();
    }

    private void ouvrir(Class<?> ecran) {
        startActivity(new Intent(this, ecran));
    }

    // one row: name + heart
    private View creerLigne(String nom, ViewGroup parent) {
        LinearLayout ligne = new LinearLayout(parent.getContext());

        TextView titre = creerTexte(parent, nom, 16);
        TextView coeur = creerTexte(parent, Favoris.liste.contains(nom) ? "♥" : "♡", 22);
        coeur.setFocusable(false);   // keeps the row clickable
        coeur.setOnClickListener(v -> {
            if (!Favoris.liste.remove(nom)) Favoris.liste.add(nom);
            adapter.notifyDataSetChanged();
        });

        ligne.addView(titre, new LinearLayout.LayoutParams(0, -2, 1));
        ligne.addView(coeur);
        return ligne;
    }

    private TextView creerTexte(ViewGroup parent, String valeur, int taille) {
        TextView t = new TextView(parent.getContext());
        t.setText(valeur);
        t.setTextSize(taille);
        t.setTextColor(0xFF222222);
        t.setPadding(40, 30, 40, 30);
        return t;
    }
}