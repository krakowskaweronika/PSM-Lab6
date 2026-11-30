package com.example.laboratorium6

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.laboratorium6.ui.theme.Laboratorium6Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("CyklZycia", "MainActivity - onCreate")
        enableEdgeToEdge()
        setContent {
            Laboratorium6Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ZoneSelectionScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
    override fun onStart() {
        super.onStart()
        Log.d("CyklZycia", "MainActivity - onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("CyklZycia", "MainActivity - onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("CyklZycia", "MainActivity - onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("CyklZycia", "MainActivity - onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("CyklZycia", "MainActivity - onDestroy")
    }
}

@Composable
fun ZoneSelectionScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    val availableZones = listOf(
        "Warsaw" to "Europe/Warsaw",
        "New York" to "America/New_York",
        "Tokyo" to "Asia/Tokyo",
        "Sydney" to "Australia/Sydney",
        "Sao Paulo" to "America/Sao_Paulo",
        "Cairo" to "Africa/Cairo"
    )

    var selectedZones by rememberSaveable {
        mutableStateOf(listOf("Europe/Warsaw", "America/New_York", "Asia/Tokyo"))
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Strefy czasowe",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(availableZones) { (city, zoneId) ->
                    val isChecked = zoneId in selectedZones

                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                selectedZones = if (isChecked) {
                                    selectedZones - zoneId
                                } else {
                                    selectedZones + zoneId
                                }
                            }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = isChecked,
                                onCheckedChange = { checked ->
                                    selectedZones = if (checked) {
                                        selectedZones + zoneId
                                    } else {
                                        selectedZones - zoneId
                                    }
                                }
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = city,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                Text(
                                    text = zoneId,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.75f)
                                )
                            }
                        }
                    }
                }
            }
        }

        Button(
            onClick = {
                val intent = Intent(context, TimeActivity::class.java).apply {
                    putStringArrayListExtra(TimeActivity.EXTRA_ZONES, ArrayList(selectedZones))
                }
                context.startActivity(intent)
            },
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
                .height(50.dp)
        ) {
            Text(text = "Pokaż czas", style = MaterialTheme.typography.titleMedium)
        }
    }
}