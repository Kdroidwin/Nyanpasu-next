package com.zhenxiang.nyaa.api

import android.content.res.ColorStateList
import android.view.View
import android.widget.ImageView
import androidx.preference.PreferenceManager
import com.zhenxiang.nyaa.R
import com.zhenxiang.nyaa.util.AccentColorUtils

object CategoryIconBinder {
    fun bind(image: ImageView, category: ReleaseCategory) {
        val context = image.context
        val iconsEnabled = PreferenceManager.getDefaultSharedPreferences(context)
            .getBoolean(context.getString(R.string.category_icons_key), true)
        image.visibility = if (iconsEnabled) View.VISIBLE else View.GONE
        image.setImageResource(CategoryIcons.drawableFor(category))
        AccentColorUtils.getStoredColor(context)?.let {
            image.imageTintList = ColorStateList.valueOf(it)
        }
    }
}
