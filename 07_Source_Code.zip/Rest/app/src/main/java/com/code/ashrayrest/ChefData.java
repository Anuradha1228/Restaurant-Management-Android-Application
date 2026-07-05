package com.code.ashrayrest;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class ChefData {

    private static final String PREFS_NAME = "Chefs";

    // Add or update a chef
    public static void addChef(Context context, String name, String phone, String aadhar, String username, String password) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        try {
            JSONObject chefJson = new JSONObject();
            chefJson.put("name", name);
            chefJson.put("phone", phone);
            chefJson.put("aadhar", aadhar);
            chefJson.put("username", username);
            chefJson.put("password", password);

            editor.putString(username, chefJson.toString());
            editor.apply();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    // Remove a chef
    public static void removeChef(Context context, String username) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.remove(username);
        editor.apply();
    }

    // Edit a chef
    public static void editChef(Context context, String oldUsername, String newName, String newPhone, String newAadhar,
                                String newUsername, String newPassword) {
        removeChef(context, oldUsername); // remove old
        addChef(context, newName, newPhone, newAadhar, newUsername, newPassword); // add new
    }

    // Check if a username is already registered
    public static boolean usernameExists(Context context, String username) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.contains(username);
    }

    // Check login credentials
    public static boolean checkLogin(Context context, String username, String password) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String chefStr = prefs.getString(username, null);
        if (chefStr != null) {
            try {
                JSONObject chefJson = new JSONObject(chefStr);
                return chefJson.getString("password").equals(password);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    // Get all chefs
    public static Map<String, JSONObject> getAllChefs(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        Map<String, ?> all = prefs.getAll();
        Map<String, JSONObject> chefs = new HashMap<>();
        for (String key : all.keySet()) {
            try {
                chefs.put(key, new JSONObject(all.get(key).toString()));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return chefs;
    }
}
