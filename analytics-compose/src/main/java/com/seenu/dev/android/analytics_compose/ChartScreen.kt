package com.seenu.dev.android.analytics_compose

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ir.ehsannarmani.compose_charts.PieChart
import ir.ehsannarmani.compose_charts.models.Pie

@Composable
fun ChartScreen() {
    Scaffold(modifier = Modifier.fillMaxSize()) {
        var data by remember {
            mutableStateOf(listOf(
                Pie("Tamil", data = 99.0, color = randomColor()),
                Pie("English", data = 95.0, color = randomColor()),
                Pie("Mathematics", data = 99.0, color = randomColor()),
                Pie("Science", data = 100.0, color = randomColor()),
                Pie("Social Science", data = 97.0, color = randomColor()),
            ))
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(it), contentAlignment = Alignment.Center
        ) {

            val floatSpec = spring<Float>(
                dampingRatio = .3f,
                stiffness = Spring.StiffnessLow
            )

            PieChart(
                data = data,
                onPieClick = { pie ->
                    println("${pie.label} Clicked")
                    val pieIndex = data.indexOf(pie)
                    data =
                        data.mapIndexed { mapIndex, pie -> pie.copy(selected = pieIndex == mapIndex) }
                },
                selectedScale = 1.2f,
                spaceDegreeAnimEnterSpec = floatSpec,
                colorAnimEnterSpec = tween(300),
                scaleAnimEnterSpec = floatSpec,
                colorAnimExitSpec = tween(300),
                scaleAnimExitSpec = tween(300),
                spaceDegreeAnimExitSpec = tween(300),
                selectedPaddingDegree = 0f,
                style = Pie.Style.Fill,
                modifier = Modifier.size(300.dp),
            )
        }
    }
}

fun randomColor(): Color {
    return Color(
        red = (0..255).random(),
        green = (0..255).random(),
        blue = (0..255).random(),
        alpha = 255
    )
}