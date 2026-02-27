package com.example.themeswitcher;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatDelegate;

public class ThemeManager {

    private static final String PREF_NAME = "theme_preferences";
    private static final String KEY_THEME = "theme_mode";

    // Константы для режимов темы
    public static final int MODE_LIGHT = AppCompatDelegate.MODE_NIGHT_NO;
    public static final int MODE_DARK = AppCompatDelegate.MODE_NIGHT_YES;
    public static final int MODE_SYSTEM = AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM; // Добавлено

    public static void applyTheme(int themeMode) {
        AppCompatDelegate.setDefaultNightMode(themeMode);
    }

    public static void saveThemeMode(Context context, int themeMode) {
        SharedPreferences prefs = getPreferences(context);
        prefs.edit().putInt(KEY_THEME, themeMode).apply();
    }

    public static int loadThemeMode(Context context) {
        SharedPreferences prefs = getPreferences(context);
        return prefs.getInt(KEY_THEME, MODE_LIGHT); // По умолчанию светлая
    }

    private static SharedPreferences getPreferences(Context context) {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static int getCurrentThemeFromPrefs(Context context) {
        return loadThemeMode(context);
    }

    public static boolean isDarkTheme(Context context) {
        int currentTheme = loadThemeMode(context);
        switch (currentTheme) {
            case MODE_DARK:
                return true;
            case MODE_LIGHT:
                return false;
            case MODE_SYSTEM:
                // Для системной темы нужно проверить текущее состояние
                int currentNightMode = context.getResources().getConfiguration().uiMode
                        & android.content.res.Configuration.UI_MODE_NIGHT_MASK;
                return currentNightMode == android.content.res.Configuration.UI_MODE_NIGHT_YES;
            default:
                return false;
        }
    }

    // Метод для получения названия темы
    public static String getThemeName(Context context) {
        int currentTheme = loadThemeMode(context);
        switch (currentTheme) {
            case MODE_LIGHT:
                return "Светлая";
            case MODE_DARK:
                return "Темная";
            case MODE_SYSTEM:
                return "Системная";
            default:
                return "Неизвестная";
        }
    }
}
