package com.g3.grades.model;

import androidx.annotation.NonNull;
import androidx.room.*;

public class Tables {

    @Entity(tableName = "specialite", indices = @Index(value = "nom", unique = true))
    public static class Specialite {
        @PrimaryKey(autoGenerate = true) public int id;
        @NonNull public String nom = "";
    }

    @Entity(tableName = "programme_academique",
            foreignKeys = @ForeignKey(entity = Specialite.class, parentColumns = "id",
                    childColumns = "specialiteId", onDelete = ForeignKey.CASCADE),
            indices = @Index(value = {"specialiteId", "niveau"}, unique = true))
    public static class ProgrammeAcademique {
        @PrimaryKey(autoGenerate = true) public int id;
        public int specialiteId;
        @NonNull public String niveau = "";
    }

    @Entity(tableName = "semestre",
            foreignKeys = @ForeignKey(entity = ProgrammeAcademique.class, parentColumns = "id",
                    childColumns = "programmeId", onDelete = ForeignKey.CASCADE),
            indices = @Index(value = {"programmeId", "numero"}, unique = true))
    public static class Semestre {
        @PrimaryKey(autoGenerate = true) public int id;
        public int programmeId, numero;
    }

    @Entity(tableName = "unite",
            foreignKeys = @ForeignKey(entity = Semestre.class, parentColumns = "id",
                    childColumns = "semestreId", onDelete = ForeignKey.CASCADE),
            indices = @Index(value = {"semestreId", "nom"}, unique = true))
    public static class Unite {
        @PrimaryKey(autoGenerate = true) public int id;
        public int semestreId;
        @NonNull public String nom = "";
    }

    @Entity(tableName = "module",
            foreignKeys = @ForeignKey(entity = Unite.class, parentColumns = "id",
                    childColumns = "uniteId", onDelete = ForeignKey.CASCADE),
            indices = @Index(value = {"uniteId", "nom"}, unique = true))
    public static class Module {
        @PrimaryKey(autoGenerate = true) public int id;
        public int uniteId, coefficient, credits;
        @NonNull public String nom = "";
    }

    @Entity(tableName = "evaluation",
            foreignKeys = @ForeignKey(entity = Module.class, parentColumns = "id",
                    childColumns = "moduleId", onDelete = ForeignKey.CASCADE),
            indices = @Index(value = {"moduleId", "type"}, unique = true))
    public static class Evaluation {
        @PrimaryKey(autoGenerate = true) public int id;
        public int moduleId;
        @NonNull public String type = "";
    }

    // etudiantId 0 = guest
    @Entity(tableName = "note", primaryKeys = {"etudiantId", "evaluationId"},
            foreignKeys = @ForeignKey(entity = Evaluation.class, parentColumns = "id",
                    childColumns = "evaluationId", onDelete = ForeignKey.CASCADE),
            indices = @Index("evaluationId"))
    public static class Note {
        public int etudiantId, evaluationId;
        public double valeur;
    }

    @Entity(tableName = "favori",
            foreignKeys = @ForeignKey(entity = ProgrammeAcademique.class, parentColumns = "id",
                    childColumns = "programmeId", onDelete = ForeignKey.CASCADE))
    public static class Favori {
        @PrimaryKey public int programmeId;
        public long dateAjout;
    }

    @Entity(tableName = "etudiant", indices = @Index(value = "email", unique = true))
    public static class Etudiant {
        @PrimaryKey(autoGenerate = true) public int id;
        public String nom, email, telephone, specialite, niveau, annee;
        public byte[] sel, motDePasseHash;
    }

    @Entity(tableName = "dossier_academique", primaryKeys = {"etudiantId", "programmeId"},
            foreignKeys = {
                    @ForeignKey(entity = Etudiant.class, parentColumns = "id",
                            childColumns = "etudiantId", onDelete = ForeignKey.CASCADE),
                    @ForeignKey(entity = ProgrammeAcademique.class, parentColumns = "id",
                            childColumns = "programmeId", onDelete = ForeignKey.CASCADE)},
            indices = @Index("programmeId"))
    public static class DossierAcademique {
        public int etudiantId, programmeId;
        public String annee;
        public double moyenne;
        public boolean termine;
    }

    @Entity(tableName = "historique",
            foreignKeys = @ForeignKey(entity = Etudiant.class, parentColumns = "id",
                    childColumns = "etudiantId", onDelete = ForeignKey.CASCADE),
            indices = @Index("etudiantId"))
    public static class Historique {
        @PrimaryKey(autoGenerate = true) public int id;
        public int etudiantId;
        public String action;
        public long date;
    }

    // query results, not tables
    public static class LigneCatalogue {
        public int uniteId, moduleId, coefficient, credits, evaluationId;
        public String unite, module, type;
    }

    public static class LigneDossier {
        public String programme, annee;
        public double moyenne;
        public boolean termine;
    }
}