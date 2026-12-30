package com.g3.grades.model;

import androidx.room.*;
import java.util.List;

@Dao
public interface SuiviDao {
    @Query("SELECT p.id FROM programme_academique p JOIN specialite s "
            + "ON s.id = p.specialiteId WHERE TRIM(s.nom || ' ' || p.niveau) = :programme")
    int idProgramme(String programme);

    @Query("SELECT m.nom || ' ' || e.type FROM evaluation e "
            + "JOIN module m ON m.id = e.moduleId WHERE e.id = :id")
    String nomEvaluation(int id);

    @Query("SELECT * FROM dossier_academique WHERE etudiantId = :etudiantId "
            + "AND programmeId = :programmeId")
    Tables.DossierAcademique dossier(int etudiantId, int programmeId);

    @Query("SELECT TRIM(s.nom || ' ' || p.niveau) AS programme, d.annee, d.moyenne, d.termine "
            + "FROM dossier_academique d JOIN programme_academique p ON p.id = d.programmeId "
            + "JOIN specialite s ON s.id = p.specialiteId "
            + "WHERE d.etudiantId = :etudiantId ORDER BY d.annee")
    List<Tables.LigneDossier> dossiers(int etudiantId);

    @Query("SELECT * FROM historique WHERE etudiantId = :etudiantId "
            + "ORDER BY date DESC, id DESC LIMIT 5")
    List<Tables.Historique> historique(int etudiantId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void enregistrer(Tables.DossierAcademique dossier);

    @Delete
    void supprimer(Tables.DossierAcademique dossier);

    @Insert
    void ajouter(Tables.Historique historique);
}