package com.g3.grades.model;

import androidx.room.*;
import java.util.List;

@Dao
public interface NoteDao {
    @Query("SELECT * FROM note WHERE etudiantId = :etudiantId")
    List<Tables.Note> toutes(int etudiantId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void enregistrer(Tables.Note note);

    @Query("DELETE FROM note WHERE etudiantId = :etudiantId AND evaluationId = :evaluationId")
    void supprimer(int etudiantId, int evaluationId);
}