package com.example.laboratorium6

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.laboratorium6.ui.theme.Laboratorium6Theme
import java.time.Instant
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.abs
import kotlinx.coroutines.delay
import kotlinx.serialization.Serializable



@Serializable
data object ZoneSelectionKey : NavKey

@Serializable
data class TimeKey(val zones: List<String>) : NavKey
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Laboratorium6Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val backStack = rememberNavBackStack(ZoneSelectionKey)

                    NavDisplay(
                        backStack = backStack,
                        modifier = Modifier.padding(innerPadding),
                        onBack = {
                            if (backStack.size > 1) {
                                backStack.removeAt(backStack.lastIndex)
                            }
                        },
                        entryProvider = entryProvider {
                            entry<ZoneSelectionKey> {
                                ZoneSelectionScreen(
                                    onShowTime = { selectedZones ->
                                        backStack.add(TimeKey(selectedZones))
                                    }
                                )
                            }
                            entry<TimeKey> { key ->
                                SelectedZonesScreen(zones = key.zones)
                            }
                        }
                    )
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
fun ZoneSelectionScreen(
    onShowTime: (List<String>) -> Unit,
    modifier: Modifier = Modifier
) {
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
                                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(
                                        alpha = 0.75f
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }

        Button(
            onClick = { onShowTime(selectedZones) },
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
