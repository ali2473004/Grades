package com.g3.grades;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.g3.grades.controller.*;
import com.g3.grades.model.*;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private List<String> programmes;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        programmes = AppDatabase.get(this).catalogueDao().programmes();

        findViewById(R.id.tab_favoris).setOnClickListener(v -> ouvrir(FavorisActivity.class));
        findViewById(R.id.tab_proposer).setOnClickListener(v -> ouvrir(ProposerActivity.class));
        findViewById(R.id.btn_sign_up).setOnClickListener(v -> ouvrir(SignUpActivity.class));
        findViewById(R.id.btn_sign_in).setOnClickListener(v -> ouvrir(SignInActivity.class));
        findViewById(R.id.tab_account).setOnClickListener(v -> {
            if (Comptes.actuel(this) != null) {
                ouvrir(AccountActivity.class);
            } else {
                Toast.makeText(this, "Sign in first", Toast.LENGTH_SHORT).show();
            }
        });

        ListView liste = findViewById(R.id.lv_programmes);
        adapter = new ArrayAdapter<String>(liste.getContext(),
                android.R.layout.simple_list_item_1, new ArrayList<>(programmes)) {
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView,
                                @NonNull ViewGroup parent) {
                return creerLigne(getItem(position), parent);
            }
        };
        liste.setAdapter(adapter);
        liste.setOnItemClickListener((parent, view, position, id) ->
                startActivity(new Intent(this, ProgrammeActivity.class)
                        .putExtra("titre", adapter.getItem(position))));

        EditText recherche = findViewById(R.id.et_recherche);
        recherche.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            public void onTextChanged(CharSequence s, int a, int b, int c) {}
            public void afterTextChanged(Editable s) {
                adapter.clear();
                for (String nom : programmes)
                    if (Recherche.contient(nom, s.toString())) adapter.add(nom);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.notifyDataSetChanged();
        boolean connecte = Comptes.actuel(this) != null;
        int visible = connecte ? View.GONE : View.VISIBLE;
        findViewById(R.id.btn_sign_in).setVisibility(visible);
        findViewById(R.id.btn_sign_up).setVisibility(visible);
        ViewGroup onglet = findViewById(R.id.tab_account);
        ((TextView) onglet.getChildAt(1)).setTextColor(connecte ? 0xFF222222 : 0xFFAAAAAA);
    }

    private void ouvrir(Class<?> ecran) {
        startActivity(new Intent(this, ecran));
    }

    private View creerLigne(String nom, ViewGroup parent) {
        LinearLayout ligne = new LinearLayout(parent.getContext());
        TextView titre = creerTexte(parent, nom, 16);
        TextView coeur = creerTexte(parent, Favoris.liste.contains(nom) ? "♥" : "♡", 22);
        coeur.setFocusable(false);
        coeur.setOnClickListener(v -> {
            Favoris.basculer(this, nom);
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