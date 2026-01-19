package com.kartjim.todoest.ui.views.settings

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.More
import androidx.compose.material.icons.automirrored.filled.ReadMore
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.ColorLens
import androidx.compose.material.icons.filled.Colorize
import androidx.compose.material.icons.filled.ControlPoint
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.More
import androidx.compose.material.icons.filled.MoreTime
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.ReadMore
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.kartjim.todoest.ui.component.Layout
import com.kartjim.todoest.ui.router.LocalNavController
import com.kartjim.todoest.ui.router.Routers
import com.kartjim.todoest.ui.views.settings.items.SettingsRouters

interface SettingsItemInterface {
    val label: String
    val icon: ImageVector
    val route: String?
    val color: Color?
}

enum class SettingsItem1(
    override val label: String,
    override val icon: ImageVector,
    override val route: String?,
    override val color: Color?,
) : SettingsItemInterface {
    Theme(
        "主题",
        Icons.Default.ColorLens,
        "",
        Color(76, 175, 80)
    ),
    Language(
        "多语言",
        Icons.Default.Translate,
        "" ,
        Color(68, 138, 255)
    )
}

enum class SettingsItem2(
    override val label: String,
    override val icon: ImageVector,
    override val route: String? = "",
    override val color: Color?,
) : SettingsItemInterface {
    Help(
        "帮助与反馈",
        Icons.Filled.Info,
        SettingsRouters.Help.route,
        Color.LightGray
    ),
    More(
        "更多",
        Icons.AutoMirrored.Filled.ReadMore,
        "",
        Color.LightGray
    )
}

val allSettingsItems: List<List<SettingsItemInterface>> = listOf(
    SettingsItem1.entries,
    SettingsItem2.entries,
);

@Composable
fun SettingsPage() {
    val navController = LocalNavController.current;

    Layout(
        current = Routers.Setting
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        ) {
            SettingTop()

            for (group in allSettingsItems) {
                SettingItemGroup {
                    for (item in group) {
                        SettingItem(
                            item.label,
                            item.icon,
                            item.color,
                            onClick = {
                                if (item.route != "" && item.route != null) navController.navigate(
                                    item.route!!
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SettingTop() {

}

@Composable
fun SettingItemGroup(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit = { },
) {
    val isDark = isSystemInDarkTheme();

    Surface(
        modifier = modifier.padding(10.dp),
        shape = RoundedCornerShape(8.dp),
    ) {
        Column(
            modifier = Modifier
                .background(
                    if (isDark) Color.Black
                    else Color.White
                )
                .padding(5.dp)
        ) {
            content()
        }
    }
}

@Composable
fun SettingItem(
    text: String = "",
    icon: ImageVector = Icons.Default.Tune,
    color: Color? = null,
    onClick: () -> Unit = { },
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(
                onClick = onClick
            )
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            icon,
            contentDescription = text,
            tint = color ?: MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text)
        Spacer(modifier = Modifier.weight(1f))
        Icon(
            Icons.Default.ChevronRight,
            contentDescription = text,
            tint = Color.Gray
        )
    }
}
