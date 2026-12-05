package com.zhenxiang.nyaa.util

import android.app.Activity
import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import androidx.preference.PreferenceManager
import com.zhenxiang.nyaa.R

class UIModeUtils {

    companion object {
        /**
         * Returns true when AppCompat's night mode is unchanged and the caller must
         * recreate its Activity to apply a preference-only theme change (Dark ↔ AMOLED).
         */
        fun updateUIMode(context: Context): Boolean {
            val newMode = getUiModeFromPref(context)
            val nightModeUnchanged = AppCompatDelegate.getDefaultNightMode() == newMode
            AppCompatDelegate.setDefaultNightMode(newMode)
            return nightModeUnchanged
        }

        fun applyActivityTheme(activity: Activity) {
            if (isAmoledBlackEnabled(activity)) {
                activity.setTheme(R.style.Theme_Nyaasi_Amoled)
            }
        }

        fun isAmoledBlackEnabled(context: Context): Boolean {
            val prefValue = PreferenceManager.getDefaultSharedPreferences(context)
                .getString(context.getString(R.string.ui_mode_key), null)
            return prefValue == "3"
        }

        fun getUiModeFromPref(context: Context): Int {
            val prefValue = PreferenceManager.getDefaultSharedPreferences(context)
                .getString(context.getString(R.string.ui_mode_key), null)
            return when (prefValue) {
                "0" -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
                "1" -> AppCompatDelegate.MODE_NIGHT_NO
                "2" -> AppCompatDelegate.MODE_NIGHT_YES
                "3" -> AppCompatDelegate.MODE_NIGHT_YES
                else -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
            }
        }
    }
}
