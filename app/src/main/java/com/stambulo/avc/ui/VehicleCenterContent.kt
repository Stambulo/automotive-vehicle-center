package com.stambulo.avc.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.stambulo.avc.ui.navigation.CarDomain
import com.stambulo.avc.ui.theme.AutomotiveVehicleCenterTheme
import com.stambulo.avc.ui.vehicle.VehicleStatusScreen

@Composable
fun AutomotiveVehicleCenterContent() {
    AutomotiveVehicleCenterTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
            contentColor = MaterialTheme.colorScheme.onBackground
        ) {
            VehicleCenterMainTemplate(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding(),
                carDomain = {
                    CarDomain()
                },
                content = {
                    VehicleStatusScreen()
                }
            )
        }
    }
}
