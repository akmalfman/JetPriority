package com.akmj.priority.ui.composables.tabs

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.akmj.priority.R
import com.akmj.priority.ui.theme.md_theme_light_inversePrimary
import com.akmj.priority.ui.theme.md_theme_light_onPrimary
import com.akmj.priority.ui.theme.md_theme_light_scrim
import com.akmj.priority.ui.theme.typography

/**
 * Composable function that represents the list screen of the application.
 */
@Composable
fun ProfileScreen() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = stringResource(id = R.string.profile),
            style = typography.titleLarge,
            color = md_theme_light_onPrimary
        )
    }
}