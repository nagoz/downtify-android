package com.henriquesebastiao.downtify.core.model

import kotlin.math.abs
import kotlin.math.log10
import kotlin.math.pow

/**
 * The volume scale, the same as the web player's (`frontend/src/lib/volume.js`). A level (what a player applies
 * and reports, 0..1) is a gain; a slider shows a position (0..1) that is even in decibels, so every bit of the
 * bar changes the loudness by the same amount. The very start of the bar is silence.
 */
object VolumeScale {
    const val RANGE_DB = 40f
    private const val SETTLED = 0.015f

    /** The gain of a slider [position]. */
    fun gain(position: Float): Float = when {
        position.isNaN() || position <= 0f -> 0f
        else -> 10f.pow(-RANGE_DB * (1f - position.coerceAtMost(1f)) / 20f)
    }

    /** The slider position of a [gain]; 0 below the range. */
    fun position(gain: Float): Float = when {
        gain.isNaN() || gain <= 0f -> 0f
        else -> (1f + 20f * log10(gain) / RANGE_DB).coerceIn(0f, 1f)
    }

    /** Whether the [reported] gain is the one of the [picked] position, to about a percent of the slider. */
    fun settled(picked: Float, reported: Float): Boolean = abs(picked - position(reported)) < SETTLED
}
