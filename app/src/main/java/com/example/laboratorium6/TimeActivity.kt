package com.example.laboratorium6

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.laboratorium6.ui.theme.Laboratorium6Theme
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "Wybrane strefy",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (zones.isEmpty()) {
            Text(
                text = "Brak wybranych stref",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
            )
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(zones) { zoneId ->
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = zoneId,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}