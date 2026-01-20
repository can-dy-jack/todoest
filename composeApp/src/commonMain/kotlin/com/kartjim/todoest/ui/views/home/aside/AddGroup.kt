package com.kartjim.todoest.ui.views.home.aside

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DensityMedium
import androidx.compose.material.icons.filled.DisabledByDefault
import androidx.compose.material.icons.filled.Group
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kartjim.todoest.ui.router.LocalNavController
import com.kartjim.todoest.ui.views.home.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddGroup(
) {
    val navController = LocalNavController.current
    val homeEntry = remember(navController) { navController.getBackStackEntry("home") }
    val viewModel: HomeViewModel = viewModel(homeEntry) { HomeViewModel() }
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState());
    val name = rememberTextFieldState();
    val isDark = isSystemInDarkTheme();

    Scaffold (
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = Color.White,
                ),
                title = {
                    Text(
                        "添加分组",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "back"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {
                        viewModel.addGroup(
                            name.text.toString(),
                            "",
                            "Default.DensityMedium"
                        )
                        navController.popBackStack()
                    }) {
                        Icon(
                            imageVector = Icons.Filled.Check,
                            contentDescription = "add group"
                        )
                    }
                },
                scrollBehavior = scrollBehavior,
            )
        },
    ) { innerPadding ->
        Column(
            Modifier.padding(innerPadding)
        ) {
            Column (
                modifier = Modifier.padding(10.dp)
            ) {
                Row (
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    IconButton(
                        onClick = {},
                        modifier = Modifier
                            .padding(5.dp)
                    ) {
                        Icon(
                            Icons.Default.DensityMedium,
                            contentDescription = "choose group icon"
                        )
                    }
                    TextField (
                        state = name,
                        lineLimits = TextFieldLineLimits.SingleLine,
                        placeholder = { Text("名称") },
                        modifier = Modifier.weight(1f)
                    )
                }

                Column (
                    modifier = Modifier
                        .padding(0.dp, 10.dp, 0.dp, 0.dp)
                        .fillMaxWidth()
                        .background(if (!isDark) Color.White else Color.DarkGray)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(5.dp))
                ) {
                    Text("分组颜色")

                    //
                }

                Column(
                    modifier = Modifier
                        .padding(0.dp, 10.dp, 0.dp, 0.dp)
                        .fillMaxWidth()
                        .background(if (!isDark) Color.White else Color.DarkGray)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(5.dp))
                ) {
                    Text("xxx")
                }
            }
        }
    }
}

