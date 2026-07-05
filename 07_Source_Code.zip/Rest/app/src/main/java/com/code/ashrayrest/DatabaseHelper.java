package com.code.ashrayrest;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "Ashray.db";
    public static final int DB_VERSION = 4;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL, " +
                "phone TEXT UNIQUE NOT NULL, " +
                "email TEXT UNIQUE NOT NULL, " +
                "password TEXT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        onCreate(db);
    }

    // ---------------------- VALIDATION METHODS ----------------------

    // Phone must be exactly 10 digits
    public boolean isValidPhone(String phone) {
        return phone.matches("\\d{10}");
    }

    // Email must contain @ and domain
    public boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    // Password at least 6 characters
    public boolean isValidPassword(String password) {
        return password.length() >= 6;
    }

    // ---------------------- CHECK DUPLICATES ----------------------

    public boolean emailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT id FROM users WHERE email=?",
                new String[]{email});

        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public boolean phoneExists(String phone) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT id FROM users WHERE phone=?",
                new String[]{phone});

        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // ---------------------- REGISTER USER ----------------------

    public boolean registerUser(String name, String phone, String email, String password) {

        // Validate phone
        if (!isValidPhone(phone)) return false;

        // Validate email
        if (!isValidEmail(email)) return false;

        // Validate password
        if (!isValidPassword(password)) return false;

        // Check duplicates
        if (phoneExists(phone)) return false;
        if (emailExists(email)) return false;

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("phone", phone);
        cv.put("email", email);
        cv.put("password", password);

        long res = db.insert("users", null, cv);
        return res != -1;
    }

    // ---------------------- LOGIN USER ----------------------

    public boolean loginUser(String phone, String password) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT id FROM users WHERE phone=? AND password=?",
                new String[]{phone, password});

        boolean result = cursor.getCount() > 0;
        cursor.close();
        return result;
    }

    // ---------------------- GET USER DETAILS ----------------------

    public Cursor getUser(String phone) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT name, phone, email FROM users WHERE phone=?",
                new String[]{phone});
    }
}