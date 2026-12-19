package com.example.calculator

import androidx.compose.foundation.Button
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.state
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Column
import androidx.compose.ui.layout.Row
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextStyle
import com.example.calculator.MainActivity
import com.example.calculator.R

@Composable
fun CalculatorCompose() {
    var display by remember { mutableStateOf("0") }
    var previousValue by remember { mutableStateOf<Double?>(null) }
    var currentOperator by remember { mutableStateOf<String?>(null) }
    var isNewEntry by remember { mutableStateOf(true) }
    
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterStart,
        verticalArrangement = Arrangement.Center
    ) {
        // Display
        Surface(
            modifier = Modifier.fillMaxWidth().height(100.dp)
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outline)
        {
            Text(
                text = display,
                style = MaterialTheme.typography.h4.copy(fontWeight = FontWeight.Bold)
                    .copy(color = MaterialTheme.colorScheme.onSurface)
                , modifier = Modifier.align(Alignment.End).padding(16.dp)
            )
        }
        
        // Buttons grid
        var operatorLabels = arrayOf(
            row1 = arrayOf("C", "⌫", "."),
            row2 = arrayOf("/", "×", "-"),
            row3 = arrayOf("7", "8", "9"),
            row4 = arrayOf("4", "5", "6"),
            row5 = arrayOf("1", "2", "3"),
            row6 = arrayOf("%", "0", "+")
        )
        
        ForEach(operatorLabels) { row ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(4.dp)
                .horizontalArrangement(Arrangement.SpaceEvenly)
            {
                ForEach(row) { label ->
                   when (label) {
                        "C" -> {
                            Button(
                                onClick = {
                                    display = "0"
                                    previousValue = null
                                    currentOperator = null
                                    isNewEntry = true
                                },
                                modifier = Modifier.size(64.dp),
                                backgroundColor = if (label == "C") MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.surface,
                                contentColor = if (label == "C") MaterialTheme.colorScheme.onError else MaterialTheme.colorScheme.onSurface
                            ) { Text(text = label) }
                        }
                        "⌫" -> {
                            Button(
                                onClick = {
                                    if (display.isNotEmpty() && display.length > 1) {
                                        display = display.substring(0, display.length - 1)
                                    } else {
                                        display = "0"
                                    }
                                },
                                modifier = Modifier.size(64.dp),
                                backgroundColor = MaterialTheme.colorScheme.surface,
                                contentColor = MaterialTheme.colorScheme.onSurface
                            ) { Text(text = label) }
                        }
                        "." -> {
                            Button(
                                onClick = {
                                    if (!display.contains(".")) {
                                        display = if (isNewEntry) "0." else display + "."
                                    }
                                },
                                modifier = Modifier.size(64.dp),
                                backgroundColor = MaterialTheme.colorScheme.secondary,
                                contentColor = MaterialTheme.colorScheme.onSecondary
                            ) { Text(text = label) }
                        }
                        "%" -> {
                            Button(
                                onClick = {
                                    if (display.toDoubleOrNull() != null) {
                                        val num = display.toDouble()
                                        display = (num / 100).toString()
                                        isNewEntry = true
                                    }
                                },
                                modifier = Modifier.size(64.dp),
                                backgroundColor = MaterialTheme.colorScheme.surface,
                                contentColor = MaterialTheme.colorScheme.onSurface
                            ) { Text(text = label) }
                        }
                        else -> {
                            val isNumber = label.toIntOrNull() != null
                            Button(
                                onClick = {
                                    if (isNewEntry) {
                                        display = label
                                        isNewEntry = false
                                    } else {
                                        if (display != "0" && display != "Error") {
                                            display += label
                                        }
                                    }
                                },
                                modifier = Modifier.size(64.dp),
                                backgroundColor = if (isNumber) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.primary,
                                contentColor = if (isNumber) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onPrimary
                            ) { Text(text = label) }
                        }
                    }
                }
            }
        }
        
        // Equals button
        Button(
            onClick = {
                when (previousValue, currentOperator) {
                    null, _ -> Unit
                    else -> {
                        val secondOperand = display.toDoubleOrNull()
                        if (secondOperand != null) {
                            var result: Double
                            when (currentOperator) {
                                "/" -> {
                                    if (secondOperand != 0) {
                                        result = previousValue!! / secondOperand
                                    } else {
                                        display = "Error"
                                    }
                                }
                                "*" -> result = previousValue!! * secondOperand
                                "-" -> result = previousValue!! - secondOperand
                                "+" -> result = previousValue!! + secondOperand
                                "%" -> result = previousValue!! % secondOperand
                                else -> result = previousValue
                            }
                            display = result.toString()
                            previousValue = null
                            currentOperator = null
                            isNewEntry = true
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().height(56.dp).padding(4.dp)
            .background(MaterialTheme.colorScheme.primary)
            .background(MaterialTheme.colorScheme.onPrimary)
        ) { Text(text = "=", modifier = Modifier.align(Alignment.CenterEnd), style = MaterialTheme.typography.h3.copy(fontWeight = FontWeight.Bold)) }
    }
}

@Composable
fun CalculatorScreen() {
    CalculatorCompose()
}

// Compose entry point
@Composable
fun CalculatorApp() {
    MaterialTheme {
        CalculatorScreen()
    }
}
