package com.example.welcomespace.platform

import android.app.Application
import com.pico.spatial.ui.foundation.dsl.launch
import com.example.welcomespace.mainApp

class SpatialApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        launch(::mainApp)
    }
}
