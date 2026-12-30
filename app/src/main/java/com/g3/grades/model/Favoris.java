package com.g3.grades.model;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.Set;

public class Favoris {
    public static final Set<String> liste = new LinkedHashSet<>();

    public static void basculer(Context context, String nom) {
        CatalogueDao dao = AppDatabase.get(context).catalogueDao();
        if (liste.remove(nom)) {
            dao.retirerFavori(nom);
        } else {
            liste.add(nom);
            dao.ajouterFavori(nom, System.currentTimeMillis());
        }
    }
}