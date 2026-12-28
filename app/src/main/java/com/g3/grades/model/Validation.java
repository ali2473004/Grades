package com.g3.grades.model;

import android.util.Patterns;

public class Validation {
    public static boolean nomValide(String nom) {
        return nom.length() >= 3 && nom.length() <= 50;
    }

    public static boolean emailValide(String email) {
        return email.length() <= 100 && Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    // CharSequence: checks the box without making a String copy
    public static boolean motDePasseValide(CharSequence mdp) {
        return mdp.length() >= 8 && mdp.length() <= 64;
    }

    public static boolean telephoneValide(String tel) {   // optional
        return tel.isEmpty() || tel.matches("\\+?[0-9 ]{8,15}");
    }
}