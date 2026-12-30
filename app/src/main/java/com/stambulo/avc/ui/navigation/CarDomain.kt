package com.stambulo.avc.ui.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import com.stambulo.avc.R

@Composable
fun CarDomain(
    selectedRoute: NavKey,
    onRouteSelected: (NavKey) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = stringResource(R.string.app_short_name),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary,
        )

        CarDomainItem(
            title = stringResource(R.string.vehicle_status),
            isSelected = selectedRoute == VehicleStatusRoute,
            onClick = { onRouteSelected(VehicleStatusRoute) },
        )

        CarDomainItem(
            title = stringResource(R.string.signal_explorer),
            isSelected = selectedRoute == SignalExplorerRoute,
            onClick = { onRouteSelected(SignalExplorerRoute) },
        )
    }
}
