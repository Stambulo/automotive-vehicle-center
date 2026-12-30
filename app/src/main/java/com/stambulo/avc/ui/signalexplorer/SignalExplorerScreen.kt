package com.stambulo.avc.ui.signalexplorer

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.stambulo.avc.R

@Composable
fun SignalExplorerScreen(modifier: Modifier = Modifier) {
    Text(
        text = stringResource(R.string.signal_explorer),
        modifier = modifier,
    )
}
