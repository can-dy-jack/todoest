package com.kartjim.todoest.ui.views.settings.items

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

enum class SettingsRouters (
    val route: String,
    val label: String,
    val icon: ImageVector,
    val description: String,
) {
    Help("settings/help", "设置-帮助", Icons.Default.Info, "设置-帮助"),
}

@Composable
fun SettingsRoutes (
    item:  SettingsRouters,
) {
    when (item) {
        SettingsRouters.Help -> Help()
    }
}
