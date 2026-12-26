package com.example.lab6.senya.fruits

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.*
import com.example.lab6.senya.fruits.FruitScreen
import kotlinx.coroutines.launch
import com.example.lab6.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FruitNavigation() {

    val navController = rememberNavController()

//    боковое suspend coroutine через scope
    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )
    val scope = rememberCoroutineScope()

    val currentRoute = navController
        .currentBackStackEntryAsState()
        .value?.destination?.route
//    для троеточия
    var menuExpanded by remember { mutableStateOf(false) }

    ModalNavigationDrawer(

        drawerState = drawerState,

        drawerContent = {

            ModalDrawerSheet {

                Text(
                    text = "Меню",
                    modifier = Modifier.padding(16.dp),
                    fontSize = 24.sp
                )

                fruits.forEach { fruit ->

                    NavigationDrawerItem(
                        label = { Text(fruit.title) },

                        selected = currentRoute == fruit.route,

                        onClick = {
                            navController.navigate(fruit.route)

                            scope.launch {
                                drawerState.close()
                            }
                        }
                    )
                }
            }
        }

    ) {

        Scaffold(

            topBar = {

                TopAppBar(

                    modifier = Modifier.height(56.dp), expandedHeight = 56.dp, windowInsets = WindowInsets(0, 0, 0, 0),

                    title = { Text("Фрукты") },

                    navigationIcon = {

                        IconButton(
                            onClick = {
                                scope.launch {
                                    drawerState.open()
                                }
                            }
                        ) {
                            Icon(
                                Icons.Default.Menu,
                                contentDescription = "Меню"
                            )
                        }
                    },

//                    доп кнопки
                    actions = {
                        IconButton(onClick = { menuExpanded = true }) {
                            Icon(
                                Icons.Default.MoreVert,
                                contentDescription = "Дополнительно"
                            )
                        }

                        DropdownMenu(
                            expanded = menuExpanded,
                            onDismissRequest = { menuExpanded = false }
                        ) {
                            fruits.forEach { fruit ->
                                DropdownMenuItem(
                                    text = { Text(fruit.title) },
                                    onClick = {
                                        navController.navigate(fruit.route) {
                                            launchSingleTop = true
                                        }
                                        menuExpanded = false
                                    }
                                )
                            }
                        }
                    }
                )
            },

            bottomBar = {

                NavigationBar {

                    fruits.forEach { fruit ->

                        NavigationBarItem(

                            selected = currentRoute == fruit.route,

                            onClick = {
                                navController.navigate(fruit.route) {
                                    launchSingleTop = true
                                }
                            },

                            icon = {
                                Image(
                                    painter = painterResource(id = fruit.icon),
                                    contentDescription = fruit.title,
                                    modifier = Modifier.size(28.dp)
                                )
                            },

                            label = {
                                Text(fruit.title)
                            }
                        )
                    }
                }
            }

        ) { paddingValues ->

            // Контейнер для внутренних экранов
            NavHost(

                navController = navController,

                startDestination = "orange",

//                их передает скафорд
                modifier = Modifier.padding(paddingValues)

            ) {

                composable("orange") {
                    FruitScreen(
                        title = "Апельсин",
                        image = R.drawable.orange,
                        onUpClick = {
                            navController.popBackStack()
                        }
                    )
                }

                composable("banana") {
                    FruitScreen(
                        title = "Банан",
                        image = R.drawable.banana,
                        onUpClick = {
                            navController.popBackStack()
                        }
                    )
                }

                composable("lemon") {
                    FruitScreen(
                        title = "Лимон",
                        image = R.drawable.lemon,
                        onUpClick = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}
