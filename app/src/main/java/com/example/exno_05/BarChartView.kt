package com.example.exno_05

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

class BarChartView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private var data: List<Float> = listOf()

    fun setData(newData: List<Float>) {
        data = newData
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        if (data.isEmpty()) return

        val width = width.toFloat()
        val height = height.toFloat()
        val barWidth = width / (data.size * 2 - 1)
        val maxVal = data.maxOrNull() ?: 1f

        paint.color = Color.BLUE

        data.forEachIndexed { index, value ->
            val barHeight = (value / maxVal) * height
            val left = index * 2 * barWidth
            val top = height - barHeight
            val right = left + barWidth
            val bottom = height
            canvas.drawRect(left, top, right, bottom, paint)
        }
    }
}
