package com.g3.grades.model;

import android.content.Context;
import androidx.room.*;

@Database(entities = {Tables.Specialite.class, Tables.ProgrammeAcademique.class,
        Tables.Semestre.class, Tables.Unite.class, Tables.Module.class,
        Tables.Evaluation.class, Tables.Note.class, Tables.Favori.class,
        Tables.Etudiant.class, Tables.DossierAcademique.class,
        Tables.Historique.class}, version = 6, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static AppDatabase instance;

    public abstract NoteDao noteDao();
    public abstract CatalogueDao catalogueDao();
    public abstract CompteDao compteDao();
    public abstract SuiviDao suiviDao();

    public static AppDatabase get(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "grades.db")
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration(true)  // development only
                    .build();
            Catalogue.charger(context, instance);
            Favoris.liste.addAll(instance.catalogueDao().favoris());
        }
        return instance;
    }
}