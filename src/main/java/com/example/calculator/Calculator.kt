package com.example.calculator

import androidx.compose.foundation.Button
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardShortcut
import androidx.compose.material3.
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LifecycleOwner remember
import androidx.compose.runtime.MutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.state
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Column
import androidx.compose.ui.layout.Row
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.KeyboardShift
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.SoftwareKeyboardType
import androidx.compose.ui.text.field.composeTextField
import androidx.compose.ui.unit.IntOffset
import com.example.calculator.CalculatorScreen

@Composable
fun Calculator() {
    var display by remember { mutableStateOf("0") }
    var by remember { mutableStateOf("0") }
    var operator by remember { mutableStateOf<String?>(null) }
    var by remember { mutableStateOf<Double?>(null) }
    
    Column(
        modifier = Modifier.fillMaxSize(),
        arrangement = Arrangement.Center,
        verticalArrangement = Arrangement.Center
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth().height(100.dp).background(MaterialTheme.colorScheme.surface)
        {
            Text(
                text = display,
                style = MaterialTheme.typography.h4,
                modifier = Modifier.padding(16.dp).align(Alignment.End)
            )
        }
        
        Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        {
            Button(
                onClick = { /* Clear */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.error,
                contentColor = MaterialTheme.colorScheme.onError
            ) { Text(text = "C") }
            
            Button(
                onClick = { /* Delete */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.error,
                contentColor = MaterialTheme.colorScheme.onError
            ) { Text(text = "⌫") }
            
            Button(
                onClick = { /* Decimal */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary
            ) { Text(text = ".") }
        }
        
        Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        {
            Button(
                onClick = { /* Operator / */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) { Text(text = "/") }
            
            Button(
                onClick = { /* Operator * */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) { Text(text = "×") }
            
            Button(
                onClick = { /* Operator - */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) { Text(text = "-") }
        }
        
        Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        {
            Button(
                onClick = { /* Number 7 */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) { Text(text = "7") }
            
            Button(
                onClick = { /* Number 8 */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) { Text(text = "8") }
            
            Button(
                onClick = { /* Number 9 */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) { Text(text = "9") }
        }
        
        Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        {
            Button(
                onClick = { /* Number 4 */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) { Text(text = "4") }
            
            Button(
                onClick = { /* Number 5 */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) { Text(text = "5") }
            
            Button(
                onClick = { /* Number 6 */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) { Text(text = "6") }
        }
        
        Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        {
            Button(
                onClick = { /* Number 1 */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) { Text(text = "1") }
            
            Button(
                onClick = { /* Number 2 */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) { Text(text = "2") }
            
            Button(
                onClick = { /* Number 3 */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) { Text(text = "3") }
        }
        
        Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        {
            Button(
                onClick = { /* Number 0 */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) { Text(text = "0") }
            
            Button(
                onClick = { /* Operator + */ },
                modifier = Modifier.size(64.dp),
                backgroundColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) { Text(text = "+") }
        }
        
        Button(
            onClick = { /* Equals */ },
            modifier = Modifier.fillMaxWidth().height(64.dp).padding(8.dp).backgroundColor(MaterialTheme.colorScheme.primary),
            contentColor = MaterialTheme.colorScheme.onPrimary
        ) { Text(text = "=", modifier = Modifier.align(Alignment.CenterEnd)) }
    }
}