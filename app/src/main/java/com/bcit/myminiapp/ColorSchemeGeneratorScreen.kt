package com.bcit.myminiapp

import androidx.compose.runtime.Composable
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bcit.myminiapp.colorapidata.ColorItem
import com.bcit.myminiapp.colorapidata.ColorScheme
import com.bcit.myminiapp.colorapidata.ColorSchemeRepository
import com.bcit.myminiapp.colorapidata.ColorSchemeState
import com.bcit.myminiapp.colorapidata.client
import com.bcit.myminiapp.userdata.LocalUserSession
import com.bcit.myminiapp.userdata.UsersState
import kotlinx.coroutines.launch
import kotlin.math.*

/**
 * rememberCoroutineScope(): This function creates a CoroutineScope instance that's
 * tied to this composable's lifecyle
 */
@Composable
fun ColorPickerScreen(usersState: UsersState, colorSchemeState: ColorSchemeState) {
    val userSession = LocalUserSession.current
    val currentUser by userSession.currentUser
    val currentUserID = currentUser?.uid

    val coroutineScope = rememberCoroutineScope()
    val showWarning = remember { mutableStateOf(false) }
    var selectedHex by remember { mutableStateOf("#0047AB") }
    var currentScheme by remember { mutableStateOf<ColorScheme?>(null) }
    var colors by remember { mutableStateOf<List<ColorItem>>(emptyList()) }
    var schemeType by remember { mutableStateOf("analogic") }
    var colorCount by remember { mutableIntStateOf(6) }
    var isLoading by remember { mutableStateOf(false) }
    val showFavFeedback = remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Color Scheme Generator",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // COLORWHEEL
        ColorWheel(
            onColorSelected = { colorHex -> selectedHex = colorHex },
            modifier = Modifier.size(240.dp).padding(16.dp)
        )
        // CURRENTLY SELECTED HEX COLOR
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(android.graphics.Color.parseColor(selectedHex)))
            )
            Text(
                text = "Selected: $selectedHex",
                fontSize = 18.sp,
                modifier = Modifier.padding(8.dp)
            )
        }
        // DROPDOWN MENU (SCHEME TYPE)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(8.dp)
        ) {
            Text(
                "Scheme Type: ",
                fontSize = 16.sp
            )
            DropdownMenu(
                items = listOf("monochrome", "monochrome-dark", "monochrome-light", "analogic",
                    "complement", "analogic-complement", "triad", "quad"),
                selectedItem = schemeType,
                onItemSelected = { schemeType = it }
            )
        }
        // SLIDER (COLOR COUNTER)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(8.dp)
        ) {
            Text(
                "Colors: ",
                fontSize = 16.sp)
            Slider(
                value = colorCount.toFloat(),
                onValueChange = { colorCount = it.toInt() },
                valueRange = 3f..10f,
                steps = 6,
                modifier = Modifier.width(200.dp)
            )
            Text(
                colorCount.toString(),
                modifier = Modifier.padding(start = 8.dp))
        }
        // BUTTON (GENERATE COLOR SCHEME coroutine)
        Button(
            onClick = {
            coroutineScope.launch {
                isLoading = true
                try {
                    currentScheme = colorSchemeState.fetchColorScheme(
                        seed = selectedHex.removePrefix("#"),
                        mode = schemeType,
                        count = colorCount
                    )
                    colors = colorSchemeState.extractColorsFromScheme(currentScheme!!)
                } catch (e: Exception) {
                    e.printStackTrace()
                } finally {
                    isLoading = false
                }
            }
        }) { Text("Generate Color Scheme") }

        if (isLoading) {
            CircularProgressIndicator()
        } else if (colors.isNotEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Color Scheme",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
                Button(
                    onClick = {
                        if (currentUserID != null) {
                            usersState.addToFavSchemes(currentScheme!!, currentUserID)
                            showFavFeedback.value = true
                            // Only show for 5 seconds
                            coroutineScope.launch {
                                kotlinx.coroutines.delay(5000) // Wait 5 seconds
                                showFavFeedback.value = false
                            }
                        } else {
                            showWarning.value = true
                        }
                    }
                ) {
                    Text("Add to favs")
                }
            }


            if (showFavFeedback.value) {
                Text(
                    text = "Added to favorites!",
                    color = Color.Green,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(4.dp)
                )
            }

            if (showWarning.value) {
                Box(
                    modifier = Modifier.fillMaxWidth().background(Color(0xFFFFEBEE), RoundedCornerShape(4.dp)).padding(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Warning, contentDescription = "Warning", tint = Color.Red, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Login to save a color scheme.", color = Color(0xFFD32F2F), fontSize = 14.sp)
                        Spacer(Modifier.weight(1f))
                        IconButton(onClick = { showWarning.value = false }) {
                            Icon(Icons.Default.Close, contentDescription = "Close Warning")
                        }
                    }
                }
            }

            // ROW OF COLORS BASED ON SCHEME
            LazyRow(
                modifier = Modifier.fillMaxWidth()
                    .padding(8.dp)
            ) {
                items(colors) { color -> RenderColorItem(color) }
            }
        }
    }
}

// Color wheel made by AI
@Composable
fun ColorWheel(
    onColorSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var centerX by remember { mutableStateOf(0f) }
    var centerY by remember { mutableStateOf(0f) }

    Canvas(
        modifier = modifier
            .pointerInput(Unit) {
                detectTapGestures { offset ->
                    // Calculate color from the position on the wheel
                    val dx = offset.x - centerX
                    val dy = offset.y - centerY
                    val radius = min(centerX, centerY)

                    val distance = sqrt(dx * dx + dy * dy)
                    if (distance <= radius) {
                        // Convert to HSV (hue, saturation, value)
                        val angle = atan2(dy, dx)
                        val hue = ((Math.toDegrees(angle.toDouble()) + 360) % 360).toFloat()
                        val saturation = (distance / radius).coerceIn(0f, 1f)

                        // Convert HSV to RGB, then to Hex
                        val hsv = floatArrayOf(hue, saturation, 1f)
                        val rgb = android.graphics.Color.HSVToColor(hsv)
                        val hex = String.format("#%06X", 0xFFFFFF and rgb)

                        onColorSelected(hex)
                    }
                }
            }
    ) {
        val radius = min(size.width, size.height) / 2
        centerX = size.width / 2
        centerY = size.height / 2

        // More efficient approach - draw color wheel using sweeping arcs
        val saturationSteps = 50
        val hueSteps = 360

        for (saturationStep in 0 until saturationSteps) {
            val innerRadius = saturationStep * radius / saturationSteps
            val outerRadius = (saturationStep + 1) * radius / saturationSteps

            for (hueStep in 0 until hueSteps) {
                val startAngle = hueStep * 360f / hueSteps
                val sweepAngle = 360f / hueSteps

                val hue = startAngle
                val saturation = outerRadius / radius

                val hsv = floatArrayOf(hue, saturation, 1f)
                val color = Color(android.graphics.Color.HSVToColor(hsv))

                // Draw an arc segment of the color wheel
                drawArc(
                    color = color,
                    startAngle = startAngle,
                    sweepAngle = sweepAngle,
                    useCenter = true,
                    topLeft = Offset(centerX - outerRadius, centerY - outerRadius),
                    size = androidx.compose.ui.geometry.Size(outerRadius * 2, outerRadius * 2)
                )
            }
        }
    }
}

@Composable
fun DropdownMenu(
    items: List<String>,
    selectedItem: String,
    onItemSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        Button(onClick = { expanded = true }) {
            Text(selectedItem)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item) },
                    onClick = {
                        onItemSelected(item)
                        expanded = false
                    }
                )
            }
        }
    }
}


