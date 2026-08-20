package com.example.automotiv

import android.text.Spannable
import android.text.SpannableString
import androidx.car.app.CarContext
import androidx.car.app.Screen
import androidx.car.app.model.Action
import androidx.car.app.model.CarLocation
import androidx.car.app.model.Distance
import androidx.car.app.model.DistanceSpan
import androidx.car.app.model.ItemList
import androidx.car.app.model.Metadata
import androidx.car.app.model.Place
import androidx.car.app.model.PlaceListMapTemplate
import androidx.car.app.model.PlaceMarker
import androidx.car.app.model.Row
import androidx.car.app.model.Template

/**
 * Hardkodirani Mostar POI podaci za Day 1.
 * Kasnije ovo zamijeniti pravim repository slojem (vidi PoiRepository ideju iz razgovora).
 */
data class Poi(
    val name: String,
    val lat: Double,
    val lon: Double,
    val description: String = ""
)

val MOSTAR_POIS = listOf(
    Poi("Stari Most", 43.3379, 17.8149, "Ikona Mostara, UNESCO spomenik"),
    Poi("Kriva Cuprija", 43.3389, 17.8117, "Najstariji most u gradu"),
    Poi("Restoran Sadrvan", 43.3384, 17.8155, "Tradicionalna bosanska kuhinja"),
    Poi("lokacija1", 37.4198, -122.0868, "description of location1"),

)

class PoiListScreen(carContext: CarContext) : Screen(carContext) {

    override fun onGetTemplate(): Template {
        val itemListBuilder = ItemList.Builder()

        MOSTAR_POIS.forEach { poi ->
            val row = Row.Builder()
                .setTitle(poi.name)
                .addText(placeholderDistanceText())
                .setMetadata(
                    Metadata.Builder()
                        .setPlace(
                            Place.Builder(CarLocation.create(poi.lat, poi.lon))
                                .setMarker(PlaceMarker.Builder().build())
                                .build()
                        )
                        .build()
                )
                .setOnClickListener {
                    screenManager.push(PoiDetailScreen(carContext, poi))
                }
                .build()
            itemListBuilder.addItem(row)
        }

        return PlaceListMapTemplate.Builder()
            .setTitle("Mostar - znamenitosti")
            .setItemList(itemListBuilder.build())
            .setHeaderAction(Action.APP_ICON)
            .build()
    }

    /**
     * DistanceSpan je OBAVEZAN na svakom Row-u u PlaceListMapTemplate,
     * inace host baca validation gresku. Za sad hardkodirana placeholder
     * vrijednost - kasnije zamijeniti pravim izracunom udaljenosti od
     * stvarne lokacije korisnika (CarHardwareManager / LocationManager).
     */
    private fun placeholderDistanceText(): SpannableString {
        return SpannableString(" ").apply {
            setSpan(
                DistanceSpan.create(Distance.create(1.0, Distance.UNIT_KILOMETERS)),
                0, 1, Spannable.SPAN_INCLUSIVE_INCLUSIVE
            )
        }
    }
}