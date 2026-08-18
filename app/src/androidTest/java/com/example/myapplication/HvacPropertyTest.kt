package com.example.myapplication

import android.car.Car
import android.car.VehicleAreaSeat
import android.car.VehiclePropertyIds
import android.car.hardware.property.CarPropertyManager
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HvacPropertyTest {

    private lateinit var car: Car
    private lateinit var carPropertyManager: CarPropertyManager

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        car = Car.createCar(context)
        carPropertyManager = car.getCarManager(Car.PROPERTY_SERVICE) as CarPropertyManager

        InstrumentationRegistry.getInstrumentation().uiAutomation
            .adoptShellPermissionIdentity(
                "android.car.permission.CONTROL_CAR_CLIMATE",
                "android.car.permission.CAR_INFO"
            )
    }

    @Test
    fun setTemperature_driverZone_valueIsApplied() {
        val zone = VehicleAreaSeat.SEAT_ROW_1_LEFT
        val targetTemp = 18.0f

        carPropertyManager.setFloatProperty(
            VehiclePropertyIds.HVAC_TEMPERATURE_SET,
            zone,
            targetTemp
        )

        // sistemu treba trenutak da propagira vrijednost
        Thread.sleep(500)

        val actualTemp = carPropertyManager.getFloatProperty(
            VehiclePropertyIds.HVAC_TEMPERATURE_SET,
            zone
        )

        assertEquals(targetTemp, actualTemp, 0.1f)
    }

    @Test
    fun toggleFan_onOff_stateChanges() {
        val zone = VehicleAreaSeat.SEAT_ROW_1_LEFT

        carPropertyManager.setBooleanProperty(
            VehiclePropertyIds.HVAC_POWER_ON, zone, true
        )
        assertTrue(carPropertyManager.getBooleanProperty(
            VehiclePropertyIds.HVAC_POWER_ON, zone
        ))
    }

    @After
    fun tearDown() {
        InstrumentationRegistry.getInstrumentation().uiAutomation
            .dropShellPermissionIdentity()
        car.disconnect()
    }
}