package com.code.ashrayrest;

import android.content.Context;
import android.content.SharedPreferences;

public class NotificationData {
    private static final String PREFS = "chef_notifications";

    public static void postNotification(Context ctx, String customerName, String message) {
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .edit()
                .putString(customerName.toLowerCase().trim(), message)
                .apply();
    }

    public static String getNotification(Context ctx, String customerName) {
        return ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .getString(customerName.toLowerCase().trim(), null);
    }

    public static void clearNotification(Context ctx, String customerName) {
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .edit()
                .remove(customerName.toLowerCase().trim())
                .apply();
    }
}
