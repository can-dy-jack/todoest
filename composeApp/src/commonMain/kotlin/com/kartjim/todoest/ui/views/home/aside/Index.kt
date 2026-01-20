package com.kartjim.todoest.ui.views.home.aside

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CreateNewFolder
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.CreateNewFolder
import androidx.compose.material.icons.outlined.FolderShared
import androidx.compose.material.icons.outlined.Inbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kartjim.todoest.ui.router.LocalNavController
import com.kartjim.todoest.ui.views.home.HomeViewModel

@Composable
fun Aside(
) {
    val navController = LocalNavController.current;
    val homeEntry = remember(navController) { navController.getBackStackEntry("home") }
    val viewModel: HomeViewModel = viewModel(homeEntry) { HomeViewModel() }
    var expanded by remember { mutableStateOf(false) }
    val groups by viewModel.groups.collectAsState()
    LaunchedEffect(Unit) {
        viewModel.getGroups()
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Spacer(modifier = Modifier.height(10.dp))

        Column(
            modifier = Modifier
                .padding(horizontal = 5.dp)
                .weight(1f)
//            .verticalScroll(rememberScrollState())
        ) {
            GroupItem(Icons.Outlined.CalendarToday, "今日", 1)
            GroupItem(Icons.Outlined.Inbox, "收集箱", 23)

            HorizontalDivider(modifier = Modifier.padding(10.dp))

            groups.forEach { item -> GroupItem(Icons.Outlined.Inbox, item.name, -1) }
        }

        Row {
            Box(
                modifier = Modifier
                    .padding(5.dp, 10.dp)
            ) {
                TextButton(onClick = { expanded = !expanded }) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "add"
                    )
                    Text("新增")
                }

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("新增分组") },
                        leadingIcon = { Icon(Icons.Default.CreateNewFolder, contentDescription = null) },
                        onClick = {
                            navController.navigate("add-group");
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            Column (
                modifier = Modifier
                    .padding(5.dp, 10.dp)
            ) {
                IconButton(
                    onClick = {
                        navController.navigate("manage-group");
                    }
                ) {
                    Icon(
                        Icons.Default.Tune,
                        contentDescription = "manage list"
                    )
                }
            }
        }
    }
}

@Composable
fun GroupItem(
    img: ImageVector,
    label: String,
    number: Number
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(32.dp))
            .clickable(
                onClick = {}
            )
            .padding(16.dp)
    ) {
        Icon(
            img,
            contentDescription = "",
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(end = 10.dp)
        )
        Text(label)
        Spacer(modifier = Modifier.weight(1f))
        Text("$number")
    }
}
