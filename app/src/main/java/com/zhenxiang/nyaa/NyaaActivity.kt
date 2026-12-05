package com.zhenxiang.nyaa

import androidx.appcompat.app.AppCompatActivity
import com.zhenxiang.nyaa.util.AccentColorUtils

/** Applies user accent colors after each screen has inflated its views. */
abstract class NyaaActivity : AppCompatActivity() {
    override fun onResume() {
        super.onResume()
        AccentColorUtils.apply(this)
    }
}
