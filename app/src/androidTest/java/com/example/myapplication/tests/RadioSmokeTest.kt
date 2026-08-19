package com.example.myapplication.tests

import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.UiDevice
import com.example.myapplication.pageobjects.RadioTestHelper
import org.junit.After
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RadioSmokeTest {

    private lateinit var device: UiDevice
    private lateinit var radio: RadioTestHelper

    @Before
    fun setup() {
        device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        device.pressHome()

        radio = RadioTestHelper(device)
        radio.launch()
    }

    @Test
    fun radioApp_opensSuccessfully() {
        assertTrue("Radio app se nije otvorio na vrijeme", radio.isOpen())
    }

    @Test
    fun tapNextStation_changesStationDisplay() {
        val stationBefore = radio.getStationChannelText()
        Log.d("RadioTest", "Stanica prije: $stationBefore")

        radio.tapSeekForward()

        val stationAfter = radio.getStationChannelText()
        Log.d("RadioTest", "Stanica poslije: $stationAfter")

        assertNotEquals(
            "Prikaz stanice se nije promijenio nakon klika na 'next'",
            stationBefore,
            stationAfter
        )
    }

    @After
    fun tearDown() {
        device.pressHome()
    }
}