package com.ifpr.wearostemplate.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.ButtonDefaults
import androidx.wear.compose.material.Icon
import androidx.wear.compose.material.Text
import androidx.wear.tooling.preview.devices.WearDevices
import com.ifpr.wearostemplate.presentation.theme.WearOSTemplateTheme

@Composable
fun RunScreen() { // Removido o parâmetro onStopClick
    val colorTopBg = Color(0xFF2C5234)
    val colorBottomBg = Color(0xFF5A9E74)
    val colorPlayButton = Color(0xFF3B5E45)
    val colorTextFast = Color(0xFFA1A1BA)
    val colorTextPace = Color(0xFF86E041)

    // VARIÁVEL DE ESTADO: true = Play ativo, false = Pause ativo
    var isPlaying by remember { mutableStateOf(true) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(colorTopBg, colorBottomBg)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(top = 26.dp, bottom = 40.dp, start = 12.dp, end = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // Métricas superiores (BPM e Tempo)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                MetricItem(
                    icon = Icons.Default.Favorite,
                    value = "108",
                    unit = "BPM"
                )
                MetricItem(
                    icon = Icons.Default.Speed,
                    value = "5:45",
                    unit = "Tempo"
                )
            }

            // Métrica de Distância
            MetricItem(
                icon = Icons.Default.Route,
                value = "5.4 KM",
                unit = "Distância"
            )

            // Botões Play e Pause
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // BOTÃO PLAY
                Button(
                    onClick = { isPlaying = true },
                    colors = ButtonDefaults.buttonColors(
                        // Selecionado (isPlaying = true): Preto | Não selecionado: Cor base (colorPlayButton)
                        backgroundColor = if (isPlaying) Color.Black else colorPlayButton,
                        // Selecionado: Verde (colorTextPace) | Não selecionado: Branco
                        contentColor = if (isPlaying) colorTextPace else Color.White
                    ),
                    shape = CircleShape,
                    modifier = Modifier.size(44.dp)
                ) {
                    Icon(imageVector = Icons.Default.PlayArrow, contentDescription = "Play")
                }

                // BOTÃO PAUSE
                Button(
                    onClick = { isPlaying = false },
                    colors = ButtonDefaults.buttonColors(
                        // Selecionado (!isPlaying = verdadeiro quando pausado): Preto | Não selecionado: Cor base
                        backgroundColor = if (!isPlaying) Color.Black else colorPlayButton,
                        // Selecionado: Verde (colorTextPace) | Não selecionado: Branco
                        contentColor = if (!isPlaying) colorTextPace else Color.White
                    ),
                    shape = CircleShape,
                    modifier = Modifier.size(44.dp)
                ) {
                    Icon(imageVector = Icons.Default.Pause, contentDescription = "Pause")
                }
            }

            // Logotipo FAST PACE
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(color = colorTextFast, fontWeight = FontWeight.Bold, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)) {
                        append("FAST ")
                    }
                    withStyle(style = SpanStyle(color = colorTextPace, fontWeight = FontWeight.Bold, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)) {
                        append("PACE")
                    }
                },
                fontSize = 22.sp
            )

            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}

@Composable
fun MetricItem(icon: ImageVector, value: String, unit: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.Black,
            modifier = Modifier.size(28.dp)
        )
        Column {
            Text(
                text = value,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            Text(
                text = unit,
                color = Color.Black,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                lineHeight = 14.sp
            )
        }
    }
}

@Preview(device = WearDevices.LARGE_ROUND, showSystemUi = true)
@Composable
fun DefaultPreview() {
    WearOSTemplateTheme {
        RunScreen()
    }
}