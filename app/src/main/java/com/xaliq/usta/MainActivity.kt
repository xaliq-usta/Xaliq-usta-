package com.xaliq.usta

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    OrderRequestScreen()
                }
            }
        }
    }
}

@Composable
private fun OrderRequestScreen() {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var workDescription by remember { mutableStateOf("") }
    val context = LocalContext.current
    val canSend = name.isNotBlank() && phone.isNotBlank() && workDescription.isNotBlank()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F6F8))
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Xaliq Usta",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF173B35)
        )
        Text(
            text = "Usta xidmətləri üçün sifariş sorğusu",
            style = MaterialTheme.typography.bodyLarge,
            color = Color(0xFF53615E)
        )

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Sorğu məlumatları", style = MaterialTheme.typography.titleMedium)
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Adınız") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("Telefon nömrəniz") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = workDescription,
                    onValueChange = { workDescription = it },
                    label = { Text("Hansı iş görülməlidir?") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3
                )
                Button(
                    onClick = {
                        val message = "Xaliq Usta üçün sifariş sorğusu\\n" +
                            "Ad: $name\\nTelefon: $phone\\nİş: $workDescription"
                        val sendIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, "Xaliq Usta sifariş sorğusu")
                            putExtra(Intent.EXTRA_TEXT, message)
                        }
                        context.startActivity(
                            Intent.createChooser(sendIntent, "Sorğunu paylaş")
                        )
                    },
                    enabled = canSend,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Sorğunu paylaş")
                }
            }
        }

        Text(
            text = "Qeyd: Sorğu telefonunuzdakı paylaşım tətbiqi ilə göndərilir. " +
                "Bu ilkin versiyada məlumatlar serverə saxlanmır.",
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF53615E)
        )
    }
}
