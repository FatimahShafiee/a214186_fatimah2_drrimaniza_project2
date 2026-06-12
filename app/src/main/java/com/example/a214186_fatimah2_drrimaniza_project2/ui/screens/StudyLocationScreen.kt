package com.example.a214186_fatimah2_drrimaniza_project2.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun StudyLocationScreen(
    onBackClick: () -> Unit
) {
    val context = LocalContext.current
    val fusedLocationClient = remember {
        LocationServices.getFusedLocationProviderClient(context)
    }

    val db = FirebaseFirestore.getInstance()
    val currentUser = FirebaseAuth.getInstance().currentUser

    var latitude by remember { mutableStateOf("Not checked in yet") }
    var longitude by remember { mutableStateOf("Not checked in yet") }
    var statusMessage by remember { mutableStateOf("Press the button to check in your study session.") }
    var lastCheckIn by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    fun saveCheckInToFirestore(
        latitudeValue: Double,
        longitudeValue: Double
    ) {
        val user = currentUser

        if (user == null) {
            statusMessage = "Please login first before checking in."
            isLoading = false
            return
        }

        val currentTime = System.currentTimeMillis()

        val checkInData = hashMapOf(
            "email" to (user.email ?: "Unknown User"),
            "latitude" to latitudeValue,
            "longitude" to longitudeValue,
            "checkedInAt" to currentTime,
            "type" to "Study Session"
        )

        db.collection("users")
            .document(user.uid)
            .collection("studyCheckIns")
            .add(checkInData)
            .addOnSuccessListener {
                latitude = String.format("%.6f", latitudeValue)
                longitude = String.format("%.6f", longitudeValue)

                lastCheckIn = SimpleDateFormat(
                    "dd MMM yyyy, hh:mm a",
                    Locale.getDefault()
                ).format(Date(currentTime))

                statusMessage = "Study session recorded successfully."
                isLoading = false
            }
            .addOnFailureListener {
                statusMessage = "Location captured, but failed to sync to Firestore."
                isLoading = false
            }
    }

    fun getCurrentStudyLocation() {
        val permissionStatus = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        )

        if (permissionStatus == PackageManager.PERMISSION_GRANTED) {
            isLoading = true
            statusMessage = "Getting your current study location..."

            fusedLocationClient.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY,
                null
            ).addOnSuccessListener { location: Location? ->
                if (location != null) {
                    saveCheckInToFirestore(
                        latitudeValue = location.latitude,
                        longitudeValue = location.longitude
                    )
                } else {
                    statusMessage = "Unable to get GPS location. Open emulator Location panel and send a coordinate."
                    isLoading = false
                }
            }.addOnFailureListener {
                statusMessage = "Failed to retrieve GPS location."
                isLoading = false
            }
        } else {
            statusMessage = "Location permission is required."
            isLoading = false
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            getCurrentStudyLocation()
        } else {
            statusMessage = "Location permission denied."
        }
    }

    fun checkInLocation() {
        val permissionStatus = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        )

        if (permissionStatus == PackageManager.PERMISSION_GRANTED) {
            getCurrentStudyLocation()
        } else {
            permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text(
            text = "📍 Study Check-In",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Use GPS to record where you start a focused study session.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Text(
                    text = "Current Study Location",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text("Time: $lastCheckIn")
                Text("Latitude: $latitude")
                Text("Longitude: $longitude")
                Text("Your study session has been saved.")

                Spacer(modifier = Modifier.height(12.dp))

                Text("Status: $statusMessage")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { checkInLocation() },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading
        ) {
            Text(
                if (isLoading)
                    "Checking In..."
                else
                    "📚 Check-In Study Session"
            )
        }

        if (lastCheckIn.isNotBlank()) {
            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(5.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "✅ Last Check-In",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Time: $lastCheckIn")
                    Text("Your study session has been saved.")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(5.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "💡 Why Study Check-In?",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "This feature helps learners track real study habits by recording where they begin focused learning sessions."
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}