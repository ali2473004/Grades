package com.g3.grades.model;

import androidx.room.*;

@Dao
public interface CompteDao {
    @Query("SELECT * FROM etudiant WHERE email = :email")
    Tables.Etudiant parEmail(String email);

    @Query("SELECT * FROM etudiant WHERE id = :id")
    Tables.Etudiant parId(int id);

    @Insert
    long ajouter(Tables.Etudiant etudiant);

    @Update
    void modifier(Tables.Etudiant etudiant);

    @Query("DELETE FROM note WHERE etudiantId = :id")
    void effacerNotes(int id);

    @Query("DELETE FROM etudiant WHERE id = :id")
    void effacer(int id);

    @Transaction
    default void supprimer(int id) {
        effacerNotes(id);
        effacer(id);
    }
}