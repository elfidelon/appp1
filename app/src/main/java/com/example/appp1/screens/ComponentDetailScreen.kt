package com.example.appp1.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.appp1.data.componentList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentDetailScreen(navController: NavController, componentId: String) {

    val item = componentList.find { it.id == componentId }

    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text(item?.name ?: "") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "")
                    }
                }
            )
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(item?.description ?: "", style = MaterialTheme.typography.bodyLarge)

            Spacer(modifier = Modifier.height(20.dp))

            when (componentId) {

                "appbars" -> {
                    TopAppBar(title = { Text("Top Bar") })
                    BottomAppBar { Text("Bottom Bar") }
                }

                "badges" -> {
                    BadgedBox(badge = { Badge { Text("5") } }) {
                        Icon(Icons.Default.Email, "")
                    }
                }

                "bottomsheet" -> {
                    var show by remember { mutableStateOf(false) }

                    Button(onClick = { show = true }) {
                        Text("Mostrar Bottom Sheet")
                    }

                    if (show) {
                        ModalBottomSheet(onDismissRequest = { show = false }) {
                            Text("Contenido del Bottom Sheet", Modifier.padding(16.dp))
                        }
                    }
                }

                "buttons" -> {
                    Column {
                        Button(onClick = {}) { Text("Botón") }
                        OutlinedButton(onClick = {}) { Text("Outlined") }
                        IconButton(onClick = {}) {
                            Icon(Icons.Default.Favorite, "")
                        }
                        FloatingActionButton(onClick = {}) {
                            Icon(Icons.Default.Add, "")
                        }
                    }
                }

                "card" -> {
                    Card {
                        Column(Modifier.padding(16.dp)) {
                            Text("Título Card")
                            Text("Contenido de ejemplo")
                        }
                    }
                }

                "carousel" -> {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        repeat(3) {
                            Card(modifier = Modifier.size(100.dp)) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text("Item $it")
                                }
                            }
                        }
                    }
                }

                "chips" -> {
                    var selected by remember { mutableStateOf(false) }

                    FilterChip(
                        selected = selected,
                        onClick = { selected = !selected },
                        label = { Text("Chip") }
                    )
                }

                "dialog" -> {
                    var show by remember { mutableStateOf(false) }

                    Button(onClick = { show = true }) {
                        Text("Mostrar Dialog")
                    }

                    if (show) {
                        AlertDialog(
                            onDismissRequest = { show = false },
                            confirmButton = {
                                TextButton(onClick = { show = false }) {
                                    Text("OK")
                                }
                            },
                            title = { Text("Alerta") },
                            text = { Text("Este es un dialog") }
                        )
                    }
                }
            }
        }
    }
}