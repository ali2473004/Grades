package com.g3.grades.model;

import android.content.Context;
import android.content.SharedPreferences;
import java.security.*;
import java.util.Arrays;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class Comptes {
    // false = this email already has an account
    public static boolean creer(Context c, Tables.Etudiant e, char[] mdp) {
        CompteDao dao = AppDatabase.get(c).compteDao();
        if (dao.parEmail(e.email) != null) {
            Arrays.fill(mdp, '0');
            return false;
        }
        e.sel = new byte[16];
        new SecureRandom().nextBytes(e.sel);
        e.motDePasseHash = hacher(mdp, e.sel);
        session(c).edit().putInt("id", (int) dao.ajouter(e)).apply();
        return true;
    }

    public static boolean connecter(Context c, String email, char[] mdp) {
        Tables.Etudiant e = AppDatabase.get(c).compteDao().parEmail(email);
        if (e == null || !MessageDigest.isEqual(e.motDePasseHash, hacher(mdp, e.sel))) {
            Arrays.fill(mdp, '0');
            return false;
        }
        session(c).edit().putInt("id", e.id).apply();
        return true;
    }

    // null = guest
    public static Tables.Etudiant actuel(Context c) {
        return AppDatabase.get(c).compteDao().parId(session(c).getInt("id", 0));
    }

    public static void deconnecter(Context c) {
        session(c).edit().clear().apply();
    }

    public static void supprimer(Context c) {
        AppDatabase.get(c).compteDao().supprimer(session(c).getInt("id", 0));
        deconnecter(c);
    }

    private static SharedPreferences session(Context c) {
        return c.getSharedPreferences("session", Context.MODE_PRIVATE);
    }

    private static byte[] hacher(char[] mdp, byte[] sel) {
        PBEKeySpec spec = new PBEKeySpec(mdp, sel, 600_000, 256);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException ex) {
            throw new IllegalStateException(ex);
        } finally {
            spec.clearPassword();
            Arrays.fill(mdp, '0');   // wipe our copy
        }
    }
}