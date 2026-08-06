package com.rohitraj.mytaskapp

import android.content.Context
import org.json.JSONArray

private const val PREFS_NAME = "task_prefs"
private const val TASKS_KEY = "tasks"

// Mirrors the web app's localStorage-backed task list (JSON.stringify/parse).
object TaskStorage {

    fun load(context: Context): MutableList<String> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(TASKS_KEY, null) ?: return mutableListOf()
        val array = JSONArray(json)
        return MutableList(array.length()) { array.getString(it) }
    }

    fun save(context: Context, tasks: List<String>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val array = JSONArray()
        tasks.forEach { array.put(it) }
        prefs.edit().putString(TASKS_KEY, array.toString()).apply()
    }
}
