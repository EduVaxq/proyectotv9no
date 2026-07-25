package com.example.nefis

import android.content.Context
import android.util.AttributeSet
import android.widget.VideoView
import kotlin.math.min

/**
 * VideoView that keeps the original video aspect ratio and fits inside the parent (letterbox/pillarbox).
 */
class AspectRatioVideoView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : VideoView(context, attrs, defStyleAttr) {

    private var videoWidth = 0
    private var videoHeight = 0

    fun setVideoSize(width: Int, height: Int) {
        if (width <= 0 || height <= 0) return
        videoWidth = width
        videoHeight = height
        requestLayout()
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val maxWidth = MeasureSpec.getSize(widthMeasureSpec)
        val maxHeight = MeasureSpec.getSize(heightMeasureSpec)

        if (videoWidth <= 0 || videoHeight <= 0 || maxWidth <= 0 || maxHeight <= 0) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec)
            return
        }

        val scale = min(
            maxWidth.toFloat() / videoWidth,
            maxHeight.toFloat() / videoHeight
        )
        val measuredWidth = (videoWidth * scale).toInt()
        val measuredHeight = (videoHeight * scale).toInt()
        setMeasuredDimension(measuredWidth, measuredHeight)
    }
}
