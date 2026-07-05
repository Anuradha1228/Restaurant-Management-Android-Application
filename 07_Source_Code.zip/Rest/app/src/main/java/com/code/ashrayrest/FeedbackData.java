package com.code.ashrayrest;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;

public class FeedbackData {

    public static void addFeedback(Context context, Feedback feedback) {

        FeedbackDBHelper dbHelper = new FeedbackDBHelper(context);
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("username", feedback.getUserName());
        values.put("rating", feedback.getRating());
        values.put("comment", feedback.getComment());

        db.insert(FeedbackDBHelper.TABLE_NAME, null, values);
        db.close();
    }

    public static ArrayList<Feedback> getFeedbackList(Context context) {

        ArrayList<Feedback> list = new ArrayList<>();
        FeedbackDBHelper dbHelper = new FeedbackDBHelper(context);
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + FeedbackDBHelper.TABLE_NAME + " ORDER BY id DESC",
                null
        );

        if (cursor.moveToFirst()) {
            do {
                String user = cursor.getString(cursor.getColumnIndexOrThrow("username"));
                int rating = cursor.getInt(cursor.getColumnIndexOrThrow("rating"));
                String comment = cursor.getString(cursor.getColumnIndexOrThrow("comment"));

                list.add(new Feedback(user, rating, comment));

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return list;
    }
}