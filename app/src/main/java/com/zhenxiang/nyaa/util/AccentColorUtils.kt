package com.zhenxiang.nyaa.util

import android.app.Activity
import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.view.View
import android.view.ViewGroup
import android.widget.CompoundButton
import android.widget.ImageView
import android.widget.ProgressBar
import androidx.appcompat.widget.SwitchCompat
import androidx.core.graphics.ColorUtils
import androidx.preference.PreferenceManager
import com.google.android.material.button.MaterialButton
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.navigation.NavigationBarView
import com.google.android.material.tabs.TabLayout
import com.google.android.material.textfield.TextInputLayout
import com.zhenxiang.nyaa.R
import java.util.Locale

object AccentColorUtils {
    fun getStoredHex(context: Context): String? =
        PreferenceManager.getDefaultSharedPreferences(context)
            .getString(context.getString(R.string.accent_color_key), null)
            ?.let(::normalizeHex)

    fun getStoredColor(context: Context): Int? =
        getStoredHex(context)?.let(Color::parseColor)

    fun normalizeHex(value: String): String? {
        val digits = value.trim().removePrefix("#")
        if (!digits.matches(Regex("^[0-9a-fA-F]{6}$"))) return null
        return "#${digits.uppercase(Locale.ROOT)}"
    }

    fun setStoredHex(context: Context, value: String) {
        val normalized = normalizeHex(value) ?: return
        PreferenceManager.getDefaultSharedPreferences(context).edit()
            .putString(context.getString(R.string.accent_color_key), normalized)
            .apply()
    }

    fun clearStoredHex(context: Context) {
        PreferenceManager.getDefaultSharedPreferences(context).edit()
            .remove(context.getString(R.string.accent_color_key))
            .apply()
    }

    fun apply(activity: Activity) {
        val color = getStoredColor(activity) ?: return
        val onAccent = if (ColorUtils.calculateLuminance(color) > 0.5) Color.BLACK else Color.WHITE
        tintView(activity.window.decorView, color, onAccent)
    }

    private fun tintView(view: View, accent: Int, onAccent: Int) {
        when (view) {
            is ExtendedFloatingActionButton -> {
                view.backgroundTintList = ColorStateList.valueOf(accent)
                view.setTextColor(onAccent)
                view.iconTint = ColorStateList.valueOf(onAccent)
            }
            is FloatingActionButton -> {
                view.backgroundTintList = ColorStateList.valueOf(accent)
                view.imageTintList = ColorStateList.valueOf(onAccent)
            }
            is MaterialButton -> {
                val background = view.backgroundTintList?.defaultColor
                if (background != null && Color.alpha(background) < 16) {
                    view.setTextColor(accent)
                    view.iconTint = ColorStateList.valueOf(accent)
                } else {
                    view.backgroundTintList = ColorStateList.valueOf(accent)
                    view.setTextColor(onAccent)
                    view.iconTint = ColorStateList.valueOf(onAccent)
                }
            }
            is NavigationBarView -> {
                view.itemIconTintList = checkedColors(accent, view.itemIconTintList?.defaultColor)
                view.itemTextColor = checkedColors(accent, view.itemTextColor?.defaultColor)
            }
            is TabLayout -> {
                val defaultTextColor = view.tabTextColors?.defaultColor ?: Color.GRAY
                view.setTabTextColors(defaultTextColor, accent)
                view.setSelectedTabIndicatorColor(accent)
            }
            is TextInputLayout -> {
                val focusColors = ColorStateList(
                    arrayOf(intArrayOf(android.R.attr.state_focused), intArrayOf()),
                    intArrayOf(accent, Color.GRAY)
                )
                view.setBoxStrokeColorStateList(focusColors)
                view.setHintTextColor(focusColors)
            }
            is SwitchCompat -> {
                view.thumbTintList = checkedColors(accent, Color.LTGRAY)
                view.trackTintList = checkedColors(ColorUtils.setAlphaComponent(accent, 0x80), 0x66888888)
            }
            is CompoundButton -> {
                view.buttonTintList = checkedColors(accent, Color.GRAY)
            }
            is ProgressBar -> {
                if (view.isIndeterminate) view.indeterminateTintList = ColorStateList.valueOf(accent)
                view.progressTintList = ColorStateList.valueOf(accent)
            }
            is ImageView -> {
                if (view.id == R.id.category_icon) {
                    view.imageTintList = ColorStateList.valueOf(accent)
                }
            }
        }

        if (view is ViewGroup) {
            for (index in 0 until view.childCount) {
                tintView(view.getChildAt(index), accent, onAccent)
            }
        }
    }

    private fun checkedColors(checked: Int, uncheckedFallback: Int?): ColorStateList {
        val unchecked = uncheckedFallback ?: Color.GRAY
        return ColorStateList(
            arrayOf(intArrayOf(android.R.attr.state_checked), intArrayOf()),
            intArrayOf(checked, unchecked)
        )
    }
}
