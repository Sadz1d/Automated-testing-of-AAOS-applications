package com.example.automotiv

import androidx.car.app.CarAppService
import androidx.car.app.Session
import androidx.car.app.validation.HostValidator

/**
 * Entry point koji sistem (Google Automotive App Host) pokreće da bi
 * konektovao tvoju app. Deklarisan je u AndroidManifest.xml (sledeci korak).
 */
class MyCarAppService : CarAppService() {

    override fun createHostValidator(): HostValidator {
        // ALLOW_ALL_HOSTS_VALIDATOR je ok za dev fazu.
        // Kasnije, prije produkcije, ovo treba postrožiti na konkretne dozvoljene hostove.
        return HostValidator.ALLOW_ALL_HOSTS_VALIDATOR
    }

    override fun onCreateSession(): Session {
        return MySession()
    }
}