package com.example.stask;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class TaskStorage {
    private static final String PREF_NAME = "S_TASK";
    private static final String KEY_TASKS = "TASKS";
    private final SharedPreferences prefs;
    private final Gson gson = new Gson();

    public TaskStorage(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveTasks(ArrayList<Task> list) {
        prefs.edit().putString(KEY_TASKS, gson.toJson(list)).apply();
    }

    public ArrayList<Task> loadTasks() {
        String json = prefs.getString(KEY_TASKS, "[]");
        Type type = new TypeToken<ArrayList<Task>>(){}.getType();
        ArrayList<Task> list = gson.fromJson(json, type);
        if (list == null) return new ArrayList<>();
        return list;
    }

    public void clearAll() {
        prefs.edit().remove(KEY_TASKS).apply();
    }
}
