package com.example.automotiv

import androidx.car.app.CarContext
import androidx.car.app.Screen
import androidx.car.app.model.Action
import androidx.car.app.model.Header
import androidx.car.app.model.Pane
import androidx.car.app.model.PaneTemplate
import androidx.car.app.model.Row
import androidx.car.app.model.Template

/**
 * Prvi, najjednostavniji moguci ekran - samo da dokazemo da cijeli lanac
 * (manifest -> CarAppService -> Session -> Screen -> host renderuje) radi.
 * Kasnije zamijeniti sa PlaceListMapTemplate i pravim POI podacima.
 */
class StartScreen(carContext: CarContext) : Screen(carContext) {

    override fun onGetTemplate(): Template {
        val row = Row.Builder()
            .setTitle("Radi!")
            .addText("Mostar POI - prvi korak")
            .build()

        val pane = Pane.Builder()
            .addRow(row)
            .build()

        return PaneTemplate.Builder(pane)
            .setHeader(
                Header.Builder()
                    .setTitle("Mostar POI")
                    .setStartHeaderAction(Action.APP_ICON)
                    .build()
            )
            .build()
    }
}