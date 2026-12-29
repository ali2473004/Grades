package com.g3.grades.model;

import java.util.List;
import java.util.Map;

public class CalculateurMoyenne {
    private static final boolean REGLE_DE_5 = false;   // true = turned on

    public static boolean noteValide(double n) {
        return n >= 0 && n <= 20;
    }

    // keys = the grades this module has (TD, TP, Exam); null = empty = 0
    public static double moyenneModule(Map<String, Double> notes) {
        double controle = 0;
        int nombre = 0;
        for (Map.Entry<String, Double> n : notes.entrySet()) {
            if (!n.getKey().equals("Exam")) {
                controle += valeur(n.getValue());
                nombre++;
            }
        }
        if (nombre == 0) return valeur(notes.get("Exam"));      // exam 100%
        controle /= nombre;
        if (!notes.containsKey("Exam")) return controle;        // TD/TP 100%
        return 0.4 * controle + 0.6 * valeur(notes.get("Exam"));
    }

    public static double moyennePonderee(List<Double> moyennes, List<Integer> coefs) {
        double total = 0;
        int somme = 0;
        for (int i = 0; i < moyennes.size(); i++) {
            total += moyennes.get(i) * coefs.get(i);
            somme += coefs.get(i);
        }
        return somme == 0 ? 0 : total / somme;
    }

    public static boolean estEliminatoire(Double note) {
        return REGLE_DE_5 && note != null && note <= 5;
    }

    public static String resultat(double moyenne, boolean eliminatoire) {
        double m = Math.round(moyenne * 100) / 100.0;
        if (eliminatoire || m < 7) return "FAILED";
        return m >= 10 ? "PASSED" : "RATTRAPAGE";
    }

    private static double valeur(Double n) {
        return n == null ? 0 : n;
    }
}