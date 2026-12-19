package com.example.calculator

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class CalculatorViewModel : ViewModel() {
    var currentInput by mutableStateOf("0")
    var previousInput: Double? = null
    var currentOperator: String? = null
    var isNewEntry: Boolean = true

    fun onNumberPress(number: String) {
        if (isNewEntry) {
            currentInput = number
            isNewEntry = false
        } else {
            if (currentInput != "0") {
                currentInput += number
            }
        }
    }

    fun onOperatorPress(operator: String) {
        if (currentInput != null && currentInput.isNotEmpty()) {
            previousInput = currentInput.toDouble()
            currentOperator = operator
            isNewEntry = true
        }
    }

    fun onClear() {
        currentInput = "0"
        previousInput = null
        currentOperator = null
        isNewEntry = true
    }

    fun onDelete() {
        if (currentInput != null && currentInput.isNotEmpty() && currentInput.length > 1) {
            currentInput = currentInput.substring(0, currentInput.length - 1)
        } else {
            currentInput = "0"
        }
    }

    fun onDecimalPress() {
        if (!currentInput?.contains(".") ?? true) {
            if (isNewEntry) {
                currentInput = "0."
            } else {
                currentInput += "."
            }
        }
    }

    fun onEqualsPress() {
        if (currentInput != null && currentOperator != null && previousInput != null) {
            val secondOperand = currentInput.toDouble()
            var result: Double
            when (currentOperator) {
                "+" -> result = previousInput!! + secondOperand
                "-" -> result = previousInput!! - secondOperand
                "*" -> result = previousInput!! * secondOperand
                "/" -> {
                    if (secondOperand != 0) {
                        result = previousInput!! / secondOperand
                    } else {
                        currentInput = "Error"
                        return
                    }
                }
                "%" -> {
                    result = previousInput!! % secondOperand
                }
            }
            currentInput = result.toString()
            isNewEntry = true
            previousInput = null
            currentOperator = null
        }
    }

    fun onPercentPress() {
        if (currentInput != null && previousInput != null && currentOperator == "%") {
            currentInput = (previousInput!! / 100).toString()
        }
    }

    fun getDisplayText(): String {
        return currentInput ?: "0"
    }
}

class CalculatorViewModelFactory : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = CalculatorViewModel() as T
}

fun ViewModelProvider.getCalculatorViewModel(): CalculatorViewModel {
    return ViewModelProvider(this, CalculatorViewModelFactory()).getCalculatorViewModel()
}