package com.example.habittracker.data

import android.content.Context

object HabitRepository {
    fun saveHabit(context: Context, habit: HabitData){
        val prefs = context.getSharedPreferences("habit_data", Context.MODE_PRIVATE)
        prefs.edit().apply{
            putString("title", habit.title)
            putString("task", habit.task)
            putBoolean("completed", habit.completed)
            apply()
        }
    }

    fun loadHabit(context: Context): HabitData? {
        val prefs = context.getSharedPreferences("habit_data", Context.MODE_PRIVATE)

        val title = prefs.getString("title", null)
        val task = prefs.getString("task", null)
        val completed = prefs.getBoolean("completed", false)

        if(title == null || task == null)return null
        return HabitData(title, task, completed)
    }

    fun setRememberMe(context: Context, remember: Boolean){
        val prefs = context.getSharedPreferences("habit_data", Context.MODE_PRIVATE)
        prefs.edit().putBoolean("remember", remember).apply()
    }

    fun isRemebered(context: Context): Boolean{
        val prefs = context.getSharedPreferences("habit_data", Context.MODE_PRIVATE)
        return prefs.getBoolean("remember", false)
    }
}