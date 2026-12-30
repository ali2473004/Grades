package com.g3.grades.model;

import java.text.Normalizer;
import java.util.Locale;

public class Recherche {
    // ignores capitals and accents: "genie" finds "Génie"
    public static boolean contient(String texte, String cherche) {
        return simple(texte).contains(simple(cherche).trim());
    }

    private static String simple(String s) {
        return Normalizer.normalize(s, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "").toLowerCase(Locale.ROOT);
    }
}