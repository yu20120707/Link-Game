package com.mh.match;

import android.content.Context;
import android.content.SharedPreferences;

public class CoursePrefs {
    public static final String PREF_NAME = "course_demo_prefs";
    public static final String KEY_DIFFICULTY = "difficulty";
    public static final String KEY_BGM = "bgm_enabled";
    public static final String KEY_SOUND = "sound_enabled";

    public static final String DIFFICULTY_SIMPLE = "simple";
    public static final String DIFFICULTY_NORMAL = "normal";
    public static final String DIFFICULTY_HARD = "hard";

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static String getDifficulty(Context context) {
        return prefs(context).getString(KEY_DIFFICULTY, DIFFICULTY_NORMAL);
    }

    public static int getIconTypeCount(Context context) {
        String difficulty = getDifficulty(context);
        if (DIFFICULTY_SIMPLE.equals(difficulty)) {
            return 8;
        }
        if (DIFFICULTY_HARD.equals(difficulty)) {
            return 16;
        }
        return 12;
    }

    public static int getTotalTime(Context context) {
        String difficulty = getDifficulty(context);
        if (DIFFICULTY_SIMPLE.equals(difficulty)) {
            return 120;
        }
        if (DIFFICULTY_HARD.equals(difficulty)) {
            return 100;
        }
        return 110;
    }
}
