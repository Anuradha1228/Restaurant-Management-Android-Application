package com.code.ashrayrest;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class OffersData {
    private static final String PREFS = "offers_prefs";
    private static final String KEY   = "offers_json";

    public static List<Offer> getOffers(Context ctx) {
        List<Offer> list = new ArrayList<>();
        try {
            String json = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    .getString(KEY, "[]");
            JSONArray arr = new JSONArray(json);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                list.add(new Offer(
                        o.optString("title"),
                        o.optString("description"),
                        o.optInt("discount", 0)
                ));
            }
        } catch (Exception ignored) {}
        return list;
    }

    public static void addOffer(Context ctx, String title, String description, int discount) {
        try {
            SharedPreferences prefs = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
            JSONArray arr = new JSONArray(prefs.getString(KEY, "[]"));
            JSONObject o = new JSONObject();
            o.put("title", title);
            o.put("description", description);
            o.put("discount", discount);
            arr.put(o);
            prefs.edit().putString(KEY, arr.toString()).apply();
        } catch (Exception ignored) {}
    }

    public static void removeOffer(Context ctx, int index) {
        try {
            SharedPreferences prefs = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
            JSONArray arr = new JSONArray(prefs.getString(KEY, "[]"));
            JSONArray updated = new JSONArray();
            for (int i = 0; i < arr.length(); i++) {
                if (i != index) updated.put(arr.get(i));
            }
            prefs.edit().putString(KEY, updated.toString()).apply();
        } catch (Exception ignored) {}
    }

    public static void clearOffers(Context ctx) {
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .edit().putString(KEY, "[]").apply();
    }
}
