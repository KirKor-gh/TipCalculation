package com.example.tipcalculation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tipcalculation.ui.theme.TipCalculationTheme
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TipCalculationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Order(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Order(modifier: Modifier = Modifier) {
    var orderAmount by remember { mutableStateOf("") }
    var Count by remember { mutableStateOf("") }
    var sliderValue by remember { mutableStateOf(0f) }

    val discount = when (Count.toIntOrNull() ?: 0) {
        in 1..2 -> 3
        in 3..5 -> 5
        in 6..10 -> 7
        in 11..Int.MAX_VALUE -> 10
        else -> 0
    }

    // Функция для расчета итоговой суммы
    fun calculateTotalAmount(): Pair<Double, Double> {
        val amount = orderAmount.toDoubleOrNull() ?: 0.0
        val tipPercentage = sliderValue

        // Сумма без учета скидки
        val amountWithoutDiscount = amount + (amount * tipPercentage / 100)

        // Сумма с учетом скидки
        val discountAmount = amount * discount / 100
        val amountAfterDiscount = amount - discountAmount
        val amountWithDiscount = amountAfterDiscount + (amountAfterDiscount * tipPercentage / 100)

        return Pair(amountWithoutDiscount, amountWithDiscount)
    }

    val (totalWithoutDiscount, totalWithDiscount) = calculateTotalAmount()

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
            .padding(top = 50.dp)
            .padding(horizontal = 20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Сумма заказа:",
                fontSize = 15.sp,
                modifier = Modifier.padding(end = 8.dp)
            )
            Box(
                modifier = Modifier
                    .width(150.dp)
                    .height(20.dp)
                    .background(Color(0xFFFFC0CB))
                    .padding(horizontal = 4.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                androidx.compose.foundation.text.BasicTextField(
                    modifier = Modifier
                        .width(150.dp),
                    value = orderAmount,
                    onValueChange = { orderAmount = it },
                    singleLine = true,
                    textStyle = androidx.compose.ui.text.TextStyle(
                        fontSize = 14.sp,
                        color = Color.Black
                    )
                )
            }
            Text(
                text = "руб.",
                fontSize = 15.sp,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Количество блюд:",
                fontSize = 15.sp,
                modifier = Modifier.padding(end = 8.dp)
            )
            Box(
                modifier = Modifier
                    .width(50.dp)
                    .height(20.dp)
                    .background(Color(0xFFFFC0CB))
                    .padding(horizontal = 4.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                androidx.compose.foundation.text.BasicTextField(
                    modifier = Modifier
                        .width(50.dp),
                    value = Count,
                    onValueChange = { Count = it },
                    singleLine = true,
                    textStyle = androidx.compose.ui.text.TextStyle(
                        fontSize = 14.sp,
                        color = Color.Black
                    )
                )
            }
        }

        Column {
            Text(
                text = "Чаевые: ${sliderValue.roundToInt()}%",
                fontSize = 15.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Slider(
                value = sliderValue,
                onValueChange = { sliderValue = it },
                valueRange = 0f..25f,
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "0%")
                Text(text = "25%")
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth(),
        ) {
            Text(
                text = "Скидка:",
                fontSize = 20.sp,
                modifier = modifier.padding(top = 10.dp)
            )
            Row {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    androidx.compose.material3.RadioButton(
                        selected = discount == 3,
                        onClick = {},
                        enabled = false
                    )
                    Text("3%")
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    androidx.compose.material3.RadioButton(
                        selected = discount == 5,
                        onClick = {},
                        enabled = false
                    )
                    Text("5%")
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    androidx.compose.material3.RadioButton(
                        selected = discount == 7,
                        onClick = {},
                        enabled = false
                    )
                    Text("7%")
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    androidx.compose.material3.RadioButton(
                        selected = discount == 10,
                        onClick = {},
                        enabled = false
                    )
                    Text("10%")
                }
            }
        }

        // Отображение результатов расчета
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
                .background(Color(0xFFF0F0F0))
                .padding(16.dp)
        ) {
            Text(
                text = "Результаты расчета:",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = "Сумма без скидки: ${"%.2f".format(totalWithoutDiscount)} руб.",
                fontSize = 16.sp,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            Text(
                text = "Сумма со скидкой ${discount}%: ${"%.2f".format(totalWithDiscount)} руб.",
                fontSize = 16.sp,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun OrderPreview() {
    TipCalculationTheme {
        Order()
    }
}