package com.g3.grades.model;

import androidx.room.*;
import java.util.List;

@Dao
public interface CatalogueDao {
    @Query("SELECT TRIM(s.nom || ' ' || p.niveau) FROM programme_academique p "
            + "JOIN specialite s ON s.id = p.specialiteId ORDER BY s.id, p.niveau")
    List<String> programmes();

    @Query("SELECT nom FROM specialite ORDER BY nom")
    List<String> specialites();

    @Query("SELECT p.niveau FROM programme_academique p JOIN specialite s "
            + "ON s.id = p.specialiteId WHERE s.nom = :specialite ORDER BY p.niveau")
    List<String> niveaux(String specialite);

    @Query("SELECT u.id AS uniteId, u.nom AS unite, m.id AS moduleId, m.nom AS module, "
            + "m.coefficient, m.credits, e.id AS evaluationId, e.type FROM evaluation e "
            + "JOIN module m ON e.moduleId = m.id JOIN unite u ON m.uniteId = u.id "
            + "JOIN semestre se ON u.semestreId = se.id "
            + "JOIN programme_academique p ON se.programmeId = p.id "
            + "JOIN specialite s ON p.specialiteId = s.id "
            + "WHERE TRIM(s.nom || ' ' || p.niveau) = :programme AND se.numero = :numero "
            + "ORDER BY u.id, m.id, e.id")
    List<Tables.LigneCatalogue> lignes(String programme, int numero);

    @Query("SELECT TRIM(s.nom || ' ' || p.niveau) FROM favori f "
            + "JOIN programme_academique p ON p.id = f.programmeId "
            + "JOIN specialite s ON s.id = p.specialiteId ORDER BY f.dateAjout")
    List<String> favoris();

    @Query("INSERT OR IGNORE INTO favori (programmeId, dateAjout) "
            + "SELECT p.id, :date FROM programme_academique p "
            + "JOIN specialite s ON s.id = p.specialiteId "
            + "WHERE TRIM(s.nom || ' ' || p.niveau) = :programme")
    void ajouterFavori(String programme, long date);

    @Query("DELETE FROM favori WHERE programmeId IN (SELECT p.id FROM programme_academique p "
            + "JOIN specialite s ON s.id = p.specialiteId "
            + "WHERE TRIM(s.nom || ' ' || p.niveau) = :programme)")
    void retirerFavori(String programme);

    @Query("SELECT id FROM specialite WHERE nom = :nom")
    Integer idSpecialite(String nom);
    @Query("SELECT id FROM programme_academique WHERE specialiteId = :parent AND niveau = :niveau")
    Integer idProgramme(int parent, String niveau);
    @Query("SELECT id FROM semestre WHERE programmeId = :parent AND numero = :numero")
    Integer idSemestre(int parent, int numero);
    @Query("SELECT id FROM unite WHERE semestreId = :parent AND nom = :nom")
    Integer idUnite(int parent, String nom);
    @Query("SELECT id FROM module WHERE uniteId = :parent AND nom = :nom")
    Integer idModule(int parent, String nom);
    @Query("SELECT id FROM evaluation WHERE moduleId = :parent AND type = :type")
    Integer idEvaluation(int parent, String type);

    @Insert long ajouter(Tables.Specialite s);
    @Insert long ajouter(Tables.ProgrammeAcademique p);
    @Insert long ajouter(Tables.Semestre s);
    @Insert long ajouter(Tables.Unite u);
    @Insert long ajouter(Tables.Module m);
    @Insert long ajouter(Tables.Evaluation e);
    @Update void modifier(Tables.Module m);
}