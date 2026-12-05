package com.zhenxiang.nyaa.api

import com.zhenxiang.nyaa.R

/** Local vector artwork keeps category labels identifiable without remote image requests. */
object CategoryIcons {
    fun drawableFor(category: ReleaseCategory): Int {
        return when (category.getDataSource()) {
            ApiDataSource.NYAA_SI -> when (category.getId()) {
                "1_0" -> R.drawable.category_anime_tv
                "1_1" -> R.drawable.category_music
                "1_2", "1_3" -> R.drawable.category_translation
                "1_4" -> R.drawable.category_document
                "2_0", "2_1", "2_2" -> R.drawable.category_headphones
                "3_0" -> R.drawable.category_book
                "3_1", "3_2" -> R.drawable.category_translation
                "3_3" -> R.drawable.category_document
                "4_0", "4_4" -> R.drawable.category_movie
                "4_1", "4_3" -> R.drawable.category_translation
                "4_2" -> R.drawable.category_video
                "5_0" -> R.drawable.category_image
                "5_1" -> R.drawable.ic_outline_color_lens_24
                "5_2" -> R.drawable.category_camera
                "6_0" -> R.drawable.category_code
                "6_1" -> R.drawable.category_apps
                "6_2" -> R.drawable.category_gamepad
                else -> R.drawable.category_all
            }
            ApiDataSource.SUKEBEI_NYAA_SI -> when (category.getId()) {
                "1_0" -> R.drawable.ic_outline_color_lens_24
                "1_1" -> R.drawable.category_anime_tv
                "1_2", "1_4" -> R.drawable.category_book
                "1_3" -> R.drawable.category_gamepad
                "1_5" -> R.drawable.category_image
                "2_0" -> R.drawable.category_people
                "2_1" -> R.drawable.category_camera
                "2_2" -> R.drawable.category_video
                else -> R.drawable.category_all
            }
        }
    }
}
