package com.stambulo.avc.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val CarDomainWidth = 200.dp

@Composable
fun VehicleCenterMainTemplate(
    carDomain: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Row(modifier = modifier) {
        Surface(
            modifier = Modifier
                .width(CarDomainWidth)
                .fillMaxHeight(),
            color = MaterialTheme.colorScheme.surface,
        ) {
            carDomain()
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
        ) {
            content()
        }
    }
}
