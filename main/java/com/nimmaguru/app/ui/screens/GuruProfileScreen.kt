package com.nimmaguru.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.nimmaguru.app.viewmodel.NimmaGuruViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GuruProfileScreen(
    navController: NavController,
    viewModel: NimmaGuruViewModel
) {
    val currentUser by viewModel.currentUser.collectAsState()
    
    var subject by remember { mutableStateOf("") }
    var dateInput by remember { mutableStateOf("2026-05-15") } // YYYY-MM-DD
    var timeInput by remember { mutableStateOf("10:00 AM") } // HH:MM AM/PM
    var showSnackbar by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Guru Profile",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Welcome ${currentUser?.name ?: ""}. Add a new teaching session.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.secondary
        )
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = subject,
            onValueChange = { subject = it },
            label = { Text("Subject / Activity (e.g., Math, Carpentry)") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))
        
        OutlinedTextField(
            value = dateInput,
            onValueChange = { dateInput = it },
            label = { Text("Date (YYYY-MM-DD)") },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("2026-06-01") }
        )
        Text("Tip: Sessions before today automatically hide from the calendar.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
        
        Spacer(modifier = Modifier.height(12.dp))
        
        OutlinedTextField(
            value = timeInput,
            onValueChange = { timeInput = it },
            label = { Text("Time (e.g. 10:00 AM)") },
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = {
                if (subject.isNotEmpty() && dateInput.isNotEmpty()) {
                    viewModel.saveGuruSession(subject, dateInput, timeInput)
                    showSnackbar = true
                    subject = ""
                    dateInput = "2026-05-15"
                    timeInput = "10:00 AM"
                }
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text("Add Session to Calendar", fontSize = MaterialTheme.typography.titleMedium.fontSize, fontWeight = FontWeight.Bold, color = Color.White)
        }
        
        if (showSnackbar) {
            Spacer(modifier = Modifier.height(16.dp))
            Text("Session added to Calendar successfully!", color = MaterialTheme.colorScheme.primary)
        }
    }
}
