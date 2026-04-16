package com.example.bottomnavbar

import android.content.Intent
import android.provider.AlarmClock
import android.provider.Settings
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable // IMPORTANTE
import androidx.compose.ui.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.bottomnavbar.screens.*
import androidx.compose.foundation.*

@Composable
fun MainScreen() {
    val context = LocalContext.current

    // Usamos rememberSaveable para que al voltear la pantalla NO se pierda el estado
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }
    var fabExpanded by rememberSaveable { mutableStateOf(false) }

    val navItemList = listOf(
        NavItem(stringResource(R.string.home_screen), Icons.Default.Home),
        NavItem(stringResource(R.string.favorites_screen), Icons.Default.Favorite),
        NavItem(stringResource(R.string.notification_screen), Icons.Default.Notifications),
        NavItem(stringResource(R.string.settings_screen), Icons.Default.Settings),
        NavItem(stringResource(R.string.profile_screen), Icons.Default.LocationOn)
    )

    Scaffold(
        bottomBar = {
            if (selectedIndex != 4) {
                NavigationBar {
                    navItemList.forEachIndexed { index, navItem ->
                        NavigationBarItem(
                            selected = selectedIndex == index,
                            onClick = {
                                selectedIndex = index
                                fabExpanded = false
                            },
                            icon = { Icon(navItem.icon, contentDescription = null) },
                            label = { Text(navItem.label) }
                        )
                    }
                }
            }
        },
        floatingActionButton = {
            Column(horizontalAlignment = Alignment.End) {
                if (fabExpanded) {
                    // ACCIÓN 1: Idioma
                    SmallFloatingActionButton(
                        onClick = { context.startActivity(Intent(Settings.ACTION_LOCALE_SETTINGS)) },
                        modifier = Modifier.padding(bottom = 8.dp)
                    ) { Icon(Icons.Default.Person, contentDescription = null) }

                    // ACCIÓN 2: Compartir
                    SmallFloatingActionButton(
                        onClick = {
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, "App BottomNav lista")
                            }
                            context.startActivity(Intent.createChooser(intent, null))
                        },
                        modifier = Modifier.padding(bottom = 8.dp)
                    ) { Icon(Icons.Default.Share, contentDescription = null) }

                    // ACCIÓN 3 (NUEVA): Abrir Alarmas
                    SmallFloatingActionButton(
                        onClick = {
                            val intent = Intent(AlarmClock.ACTION_SHOW_ALARMS)
                            context.startActivity(intent)
                        },
                        modifier = Modifier.padding(bottom = 8.dp)
                    ) { Icon(Icons.Default.Notifications, contentDescription = null) }
                }

                FloatingActionButton(onClick = { fabExpanded = !fabExpanded }) {
                    Icon(if (fabExpanded) Icons.Default.Close else Icons.Default.Add, null)
                }
            }
        }
    ) { innerPadding ->
        val modifier = Modifier.padding(innerPadding)
        when (selectedIndex) {
            0 -> HomeScreen(modifier)
            1 -> FavoriteScreen(modifier)
            2 -> NotificationScreen(modifier)
            3 -> SettingsScreen(modifier)
            4 -> ProfileScreen(modifier)
        }
    }
}