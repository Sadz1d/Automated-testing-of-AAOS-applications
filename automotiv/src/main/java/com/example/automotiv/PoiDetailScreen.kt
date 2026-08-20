package com.example.automotiv

import android.content.Intent
import android.net.Uri
import androidx.car.app.CarContext
import androidx.car.app.CarToast
import androidx.car.app.Screen
import androidx.car.app.model.Action
import androidx.car.app.model.CarIcon
import androidx.car.app.model.Pane
import androidx.car.app.model.PaneTemplate
import androidx.car.app.model.Row
import androidx.car.app.model.Template
import androidx.core.graphics.drawable.IconCompat

class PoiDetailScreen(carContext: CarContext, private val poi: Poi) : Screen(carContext) {

    override fun onGetTemplate(): Template {
        val row = Row.Builder()
            .setTitle(poi.name)
            .addText(poi.description)
            .build()

        val navigateAction = Action.Builder()
            .setTitle("Navigate")
            .setOnClickListener {
                val uri = Uri.parse("geo:${poi.lat},${poi.lon}?q=${poi.lat},${poi.lon}(${poi.name})")
                val intent = Intent(CarContext.ACTION_NAVIGATE, uri)
                try {
                    carContext.startCarApp(intent)
                } catch (e: Exception) {
                    //if the car doesnt have preinstalled map app
                    CarToast.makeText(
                        carContext,
                        "Nema instalirane navigacione app na ovom uredjaju",
                        CarToast.LENGTH_LONG
                    ).show()
                }
            }
            .build()

        val pane = Pane.Builder()
            .addRow(row)
            .addAction(navigateAction)
            .build()

        return PaneTemplate.Builder(pane)
            .setHeaderAction(Action.BACK)
            .build()
    }
}