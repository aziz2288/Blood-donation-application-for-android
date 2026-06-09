package com.example.blooddonationapplication;

import android.content.Context;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.blooddonationapplication.model.DonationModel;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "DonationsDB";
    public static final int DATABASE_VERSION = 1; // Nouvelle version pour indiquer une modification

    // Donations table
    public static final String TABLE_DONATIONS = "Donations";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TYPE = "type";
    public static final String COLUMN_QUANTITY = "quantity";
    public static final String COLUMN_STATUT = "statut";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Création de la table Donations
        String createDonationsTableQuery = "CREATE TABLE " + TABLE_DONATIONS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_TYPE + " TEXT NOT NULL, " +
                COLUMN_QUANTITY + " INTEGER NOT NULL, " +
                COLUMN_STATUT + " TEXT NOT NULL)";
        db.execSQL(createDonationsTableQuery);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Supprime et recrée la table en cas de mise à jour de la base de données
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DONATIONS);
        onCreate(db);
    }
    public List<DonationModel> getAll() {
        List<DonationModel> donations = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_DONATIONS, null);

        if (cursor.moveToFirst()) {
            do {
                DonationModel donation = new DonationModel();
                donation.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                donation.setType(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TYPE)));
                donation.setQuantity(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTITY)));
                donation.setStatus(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATUT)));
                donations.add(donation);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return donations;
    }

    public void addDonation(String type, int quantity, String statut) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        // Ajout des valeurs
        values.put(COLUMN_TYPE, type);
        values.put(COLUMN_QUANTITY, quantity);
        values.put(COLUMN_STATUT, statut);

        // Insertion de la ligne
        db.insert(TABLE_DONATIONS, null, values);

        // Fermeture de la base de données
        db.close();
    }

    public DonationModel getDonById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(
                TABLE_DONATIONS,
                null,
                COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)},
                null,
                null,
                null
        );

        if (cursor != null && cursor.moveToFirst()) {
            DonationModel donation = new DonationModel();
            donation.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            donation.setType(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TYPE)));
            donation.setQuantity(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTITY)));
            donation.setStatus(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATUT)));
            cursor.close();
            return donation;
        }

        if (cursor != null) cursor.close();
        return null;
    }
}
