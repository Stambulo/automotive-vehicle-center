package com.stambulo.avc.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.stambulo.avc.ui.navigation.CarDomain
import com.stambulo.avc.ui.navigation.SignalExplorerRoute
import com.stambulo.avc.ui.navigation.VehicleStatusRoute
import com.stambulo.avc.ui.signalexplorer.SignalExplorerScreen
import com.stambulo.avc.ui.theme.AutomotiveVehicleCenterTheme
import com.stambulo.avc.ui.vehicle.VehicleStatusScreen

@Composable
fun AutomotiveVehicleCenterContent() {
    AutomotiveVehicleCenterTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
            contentColor = MaterialTheme.colorScheme.onBackground,
        ) {
            val backStack = rememberNavBackStack(VehicleStatusRoute)

            VehicleCenterMainTemplate(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding(),
                carDomain = {
                    CarDomain(
                        selectedRoute = backStack.last(),
                        onRouteSelected = { route ->
                            if (route != backStack.last()) {
                                while (backStack.size > 1) {
                                    backStack.removeLastOrNull()
                                }

                                if (route != VehicleStatusRoute) {
                                    backStack.add(route)
                                }
                            }
                        },
                    )
                },
                content = {
                    NavDisplay(
                        backStack = backStack,
                        onBack = {
                            if (backStack.size > 1) {
                                backStack.removeLastOrNull()
                            }
                        },
                        entryProvider = { key ->
                            when (key) {
                                VehicleStatusRoute -> NavEntry(key) {
                                    VehicleStatusScreen()
                                }

                                SignalExplorerRoute -> NavEntry(key) {
                                    SignalExplorerScreen()
                                }

                                else -> error("Unknown navigation key: $key")
                            }
                        },
                    )
                },
            )
        }
    }
}
