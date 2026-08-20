package com.example.automotiv

import android.content.Intent
import androidx.car.app.Screen
import androidx.car.app.Session

/**
 * Predstavlja jednu "sesiju" tvoje app-e na ekranu automobila.
 * Njen jedini posao ovdje je da kaže kojim Screen-om se app otvara.
 */
class MySession : Session() {

    override fun onCreateScreen(intent: Intent): Screen {
        return PoiListScreen(carContext)
    }
}