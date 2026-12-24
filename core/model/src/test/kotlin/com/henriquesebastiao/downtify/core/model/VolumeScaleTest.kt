package com.henriquesebastiao.downtify.core.model

import kotlin.math.log10
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class VolumeScaleTest {
    @Test
    fun `the ends stay and stray values are silent or clamped`() {
        assertEquals(0f, VolumeScale.gain(0f), 0f)
        assertEquals(1f, VolumeScale.gain(1f), 0f)
        assertEquals(1f, VolumeScale.gain(3f), 0f)
        assertEquals(0f, VolumeScale.gain(Float.NaN), 0f)
        assertEquals(0f, VolumeScale.position(0f), 0f)
        assertEquals(1f, VolumeScale.position(1f), 0f)
        assertEquals(0f, VolumeScale.position(0.001f), 0f)
    }

    @Test
    fun `every percent is the same step in decibels and comes back`() {
        fun db(percent: Int) = 20 * log10(VolumeScale.gain(percent / 100f))
        for (p in 2..100) assertEquals(0.4f, db(p) - db(p - 1), 0.001f)
        for (p in 0..100) assertEquals(p / 100f, VolumeScale.position(VolumeScale.gain(p / 100f)), 0.0001f)
    }

    @Test
    fun `a report settles to the percent of the slider`() {
        assertTrue(VolumeScale.settled(0.5f, 0.1f))
        assertFalse(VolumeScale.settled(0.5f, 0.2f))
    }
}
