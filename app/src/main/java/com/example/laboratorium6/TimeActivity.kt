package com.example.laboratorium6

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.laboratorium6.ui.theme.Laboratorium6Theme
import java.time.Instant
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.abs
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.delay
class TimeActivity : ComponentActivity() {
    companion object {
        const val EXTRA_ZONES = "com.example.laboratorium6"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("CyklZycia", "TimeActivity - onCreate")
        enableEdgeToEdge()
        val receivedZones = intent.getStringArrayListExtra(EXTRA_ZONES) ?: emptyList()
        setContent {
            Laboratorium6Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SelectedZonesScreen(zones = receivedZones, modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
    override fun onStart() {
        super.onStart()
        Log.d("CyklZycia", "TimeActivity - onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("CyklZycia", "TimeActivity - onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("CyklZycia", "TimeActivity - onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("CyklZycia", "TimeActivity - onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("CyklZycia", "TimeActivity - onDestroy")
    }
}

@Composable
fun SelectedZonesScreen(zones: List<String>, modifier: Modifier = Modifier) {
    var now by remember { mutableStateOf(Instant.now()) }
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            while (true) {
                now = Instant.now()
                val millisToNextSecond = 1000L - (Instant.now().toEpochMilli() % 1000L)
                delay(millisToNextSecond)
            }
        }
    }

    val localZone = remember { ZoneId.systemDefault() }
    val localDateTime = ZonedDateTime.ofInstant(now, localZone)

    val timeFormatter = remember { DateTimeFormatter.ofPattern("HH:mm:ss") }
    val dateFormatter = remember { DateTimeFormatter.ofPattern("EEEE, d MMMM", Locale.getDefault()) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "czas lokalny",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )
        Text(
            text = localDateTime.format(timeFormatter),
            style = MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(vertical = 4.dp)
        )
        Text(
            text = localDateTime.format(dateFormatter),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )

        HorizontalDivider(modifier = Modifier.padding(vertical = 20.dp))

        if (zones.isEmpty()) {
            Text(
                text = "Brak wybranych stref",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(zones) { zoneId ->
                    val targetZone = ZoneId.of(zoneId)
                    val targetDateTime = ZonedDateTime.ofInstant(now, targetZone)
                    val cityName = zoneId.substringAfter("/").replace("_", " ")

                    val diffSeconds = targetDateTime.offset.totalSeconds - localDateTime.offset.totalSeconds
                    val diffHours = diffSeconds / 3600
                    val diffMinutes = (abs(diffSeconds) % 3600) / 60

                    val diffText = when {
                        diffSeconds == 0 -> "ten sam czas"
                        diffMinutes == 0 -> if (diffHours > 0) "+$diffHours h" else "$diffHours h"
                        else -> {
                            val sign = if (diffSeconds > 0) "+" else "-"
                            "$sign${abs(diffHours)} h $diffMinutes min"
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = cityName,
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
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = targetDateTime.format(timeFormatter),
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                Text(
                                    text = diffText,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}