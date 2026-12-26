// Full Name: Aklilu Tesfay Gebremedhn
// ID: UGR/187845/16
// Section: [ENTER YOUR SECTION]

package com.example.bmicalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BMIApp()
        }
    }
}

@Composable
fun BMIApp() {
    var weight by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }
    var bmi by remember { mutableStateOf<Double?>(null) }
    var error by remember { mutableStateOf("") }

    val background = Color(0xFF080D1B)
    val cardColor = Color(0xFF151E32)
    val blue = Color(0xFF528BFF)
    val white = Color(0xFFF5F7FF)
    val muted = Color(0xFF9AA8C2)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
            .padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "BMI",
            fontSize = 15.sp,
            color = blue,
            fontWeight = FontWeight.Bold
        )

        Text(
            "Calculator",
            fontSize = 32.sp,
            color = white,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(8.dp))

        Text(
            "Understand your body, improve your health.",
            color = muted,
            fontSize = 13.sp
        )

        Spacer(Modifier.height(32.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = cardColor
            )
        ) {
            Column(
                modifier = Modifier.padding(22.dp)
            ) {
                Text(
                    "YOUR MEASUREMENTS",
                    color = blue,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(22.dp))

                OutlinedTextField(
                    value = weight,
                    onValueChange = { weight = it },
                    label = { Text("Weight (kg)") },
                    placeholder = { Text("e.g. 65") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = white,
                        unfocusedTextColor = white,
                        focusedBorderColor = blue,
                        unfocusedBorderColor = Color(0xFF39465F),
                        focusedLabelColor = blue,
                        unfocusedLabelColor = muted,
                        cursorColor = blue
                    )
                )

                Spacer(Modifier.height(16.dp))

                OutlinedTextField(
                    value = height,
                    onValueChange = { height = it },
                    label = { Text("Height (meters)") },
                    placeholder = { Text("e.g. 1.75") },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = white,
                        unfocusedTextColor = white,
                        focusedBorderColor = blue,
                        unfocusedBorderColor = Color(0xFF39465F),
                        focusedLabelColor = blue,
                        unfocusedLabelColor = muted,
                        cursorColor = blue
                    )
                )

                Spacer(Modifier.height(24.dp))

                Button(
                    onClick = {
                        val w = weight.toDoubleOrNull()
                        val h = height.toDoubleOrNull()

                        if (w == null || h == null || w <= 0 || h <= 0) {
                            error = "Please enter valid positive measurements."
                            bmi = null
                        } else {
                            bmi = w / (h * h)
                            error = ""
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = blue
                    )
                ) {
                    Text(
                        "Calculate BMI",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                if (error.isNotEmpty()) {
                    Spacer(Modifier.height(12.dp))
                    Text(error, color = Color(0xFFFF7777))
                }

                bmi?.let { result ->
                    val category = when {
                        result < 18.5 -> "Underweight"
                        result < 25.0 -> "Normal"
                        else -> "Overweight"
                    }

                    val resultColor = when (category) {
                        "Normal" -> Color(0xFF45D69A)
                        "Underweight" -> Color(0xFFFFC46B)
                        else -> Color(0xFFFF7777)
                    }

                    Spacer(Modifier.height(24.dp))
                    HorizontalDivider(color = Color(0xFF39465F))
                    Spacer(Modifier.height(20.dp))

                    Text(
                        "YOUR BMI RESULT",
                        color = muted,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(12.dp))

                    Text(
                        "%.2f".format(result),
                        color = white,
                        fontSize = 42.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        category,
                        color = resultColor,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(Modifier.height(26.dp))

        Text(
            "HEALTH • FITNESS • WELLNESS",
            color = muted,
            fontSize = 11.sp
        )
    }
}
