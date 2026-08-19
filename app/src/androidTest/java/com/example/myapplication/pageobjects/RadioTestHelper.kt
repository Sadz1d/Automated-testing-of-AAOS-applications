package com.example.myapplication.pageobjects

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import androidx.test.core.app.ApplicationProvider
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until

/**
 * Page object za Radio aplikaciju.
 * Resource ID-jevi su DUMMY - zamijeniti stvarnim nakon
 * 'adb shell uiautomator dump' na konkretnom emulatoru.
 */
class RadioTestHelper(private val device: UiDevice) {

    companion object {
        private const val PACKAGE_NAME = "com.android.car.radio"

        private const val LAUNCH_TIMEOUT = 5_000L
        private const val ELEMENT_TIMEOUT = 3_000L

        // koristiti uiautomator dump da pronadjemo resource-id iz window_dump
        // adb shell uiautomator dump /sdcard/window_dump.xml
        // adb pull /sdcard/window_dump.xml
        private const val ID_STATION_CHANNEL = "$PACKAGE_NAME:id/station_channel"
        private const val ID_STATION_DETAILS = "$PACKAGE_NAME:id/station_details"
        private const val ID_FORWARD_BUTTON = "$PACKAGE_NAME:id/forward_button"
        private const val ID_BACK_BUTTON = "$PACKAGE_NAME:id/back_button"
        private const val ID_PLAY_BUTTON = "$PACKAGE_NAME:id/play_button"
    }

    fun launch() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val intent = Intent().apply {
            component = ComponentName(
                PACKAGE_NAME,
                "com.android.car.radio.RadioActivity"
            )
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        }
        context.startActivity(intent)

        device.wait(Until.hasObject(By.pkg(PACKAGE_NAME).depth(0)), LAUNCH_TIMEOUT)
    }

    fun isOpen(): Boolean =
        device.hasObject(By.pkg(PACKAGE_NAME).depth(0))

    fun getStationChannelText(): String? =
        device.wait(Until.findObject(By.res(ID_STATION_CHANNEL)), ELEMENT_TIMEOUT)?.text

    fun getStationDetailsText(): String? =
        device.wait(Until.findObject(By.res(ID_STATION_DETAILS)), ELEMENT_TIMEOUT)?.text

    fun tapSeekForward() {
        val button = device.wait(Until.findObject(By.res(ID_FORWARD_BUTTON)), ELEMENT_TIMEOUT)
            ?: error("Forward dugme nije pronađeno - provjeri resource id")
        button.click()
    }

    fun tapSeekBack() {
        val button = device.wait(Until.findObject(By.res(ID_BACK_BUTTON)), ELEMENT_TIMEOUT)
            ?: error("Back dugme nije pronađeno - provjeri resource id")
        button.click()
    }

    fun tapPlayPause() {
        val button = device.wait(Until.findObject(By.res(ID_PLAY_BUTTON)), ELEMENT_TIMEOUT)
            ?: error("Volume up dugme nije pronađeno - provjeri resource id")
        button.click()
    }
}