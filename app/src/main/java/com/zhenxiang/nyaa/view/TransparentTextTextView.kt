package com.zhenxiang.nyaa.view

import android.content.Context
import android.graphics.Canvas
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView

/** Draws the text as a transparent cutout in the view's background. */
class TransparentTextTextView : AppCompatTextView {

    private val textCutoutMode = PorterDuffXfermode(PorterDuff.Mode.DST_OUT)

    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    override fun draw(canvas: Canvas) {
        val layer = canvas.saveLayer(0f, 0f, width.toFloat(), height.toFloat(), null)
        val originalXfermode = paint.xfermode
        try {
            paint.xfermode = textCutoutMode
            super.draw(canvas)
        } finally {
            paint.xfermode = originalXfermode
            canvas.restoreToCount(layer)
        }
    }
}
