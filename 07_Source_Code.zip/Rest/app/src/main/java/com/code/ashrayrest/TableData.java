package com.code.ashrayrest;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.Map;

public class TableData {

    private static final String PREFS_NAME = "tables_prefs";

    // Book table
    public static void bookTable(Context context, String tableId) {
        SharedPreferences sp = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        sp.edit().putBoolean(tableId, true).apply();
    }

    // Check booked
    public static boolean isBooked(Context context, String tableId) {
        SharedPreferences sp = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return sp.getBoolean(tableId, false);
    }

    // Unbook table
    public static void unbookTable(Context context, String tableId) {
        SharedPreferences sp = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        sp.edit().putBoolean(tableId, false).apply();
    }

    // Clear all tables
    public static void clearAll(Context context) {
        SharedPreferences sp = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        sp.edit().clear().apply();
    }

    // Count booked tables
    public static int getBookedCount(Context context) {
        SharedPreferences sp = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        Map<String, ?> all = sp.getAll();

        int count = 0;
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getValue() instanceof Boolean && (Boolean) entry.getValue()) {
                count++;
            }
        }
        return count;
    }
}