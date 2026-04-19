package com.example.appp1.screens


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.appp1.data.componentList
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentListScreen(navController: NavController) {

    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text("Componentes M3") },
                actions = {
                    BadgedBox(
                        badge = { Badge { Text("3") } }
                    ) {
                        Icon(Icons.Default.Notifications, contentDescription = "")
                    }
                }
            )
        },

        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = { Icon(Icons.Default.Home, "") },
                    label = { Text("Inicio") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Icon(Icons.Default.Favorite, "") },
                    label = { Text("Favorite") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Icon(Icons.Default.Person, "") },
                    label = { Text("Perfil23") }
                )
            }
        }

    ) { padding ->

        LazyColumn(
            modifier = Modifier.padding(padding)
        ) {
            items(componentList) { item ->

                ListItem(
                    headlineContent = { Text(item.name) },
                    supportingContent = { Text(item.subtitle) },
                    leadingContent = {
                        Icon(Icons.Default.Star, contentDescription = "")
                    },
                    trailingContent = {
                        Icon(Icons.Default.ArrowForward, contentDescription = "")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            navController.navigate("detail/${item.id}")
                        }
                )

                Divider()
            }
        }
    }
}