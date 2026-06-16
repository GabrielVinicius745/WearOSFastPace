package com.ifpr.wearostemplate.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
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

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        setTheme(android.R.style.Theme_DeviceDefault)

        setContent {
            WearOSTemplateTheme {
                RunScreen()
            }
        }
    }
}

@Composable
fun RunScreen() {
    // Definição das cores baseadas na imagem fornecida
    val colorTopBg = Color(0xFF2C5234)
    val colorBottomBg = Color(0xFF5A9E74)
    val colorPlayButton = Color(0xFF3B5E45)
    val colorTextFast = Color(0xFFA1A1BA)
    val colorTextPace = Color(0xFF86E041)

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
        // Utilizamos um Column com verticalScroll para evitar que
        // elementos sejam cortados nas bordas arredondadas do relógio.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(vertical = 32.dp, horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Linha superior com os ícones de engrenagem e corredor
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Configurações",
                    tint = Color.Black,
                    modifier = Modifier.size(24.dp)
                )
                Icon(
                    imageVector = Icons.Default.DirectionsRun,
                    contentDescription = "Corredor",
                    tint = Color.Black,
                    modifier = Modifier.size(28.dp)
                )
            }

            // Linha com as métricas de BPM e Tempo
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
                    unit = "Tempo\nmin"
                )
            }

            // Métrica de Distância centralizada
            MetricItem(
                icon = Icons.Default.Route, // Ícone alternativo para a estrada
                value = "5.4",
                unit = "KM\nDistância"
            )

            // Texto de Boa Corrida
            Text(
                text = "BOA\nCORRIDA!",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                lineHeight = 22.sp
            )

            // Botões de Play e Pause
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Botão Play
                Button(
                    onClick = { /* TODO */ },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = colorPlayButton,
                        contentColor = Color.White
                    ),
                    shape = CircleShape,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "Play"
                    )
                }

                // Botão Pause
                Button(
                    onClick = { /* TODO */ },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color.Black,
                        contentColor = colorTextPace // Verde claro no ícone
                    ),
                    shape = CircleShape,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Pause,
                        contentDescription = "Pause"
                    )
                }
            }

            // Logo FAST PACE formatada com cores diferentes na mesma string
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(color = colorTextFast, fontWeight = FontWeight.Bold, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)) {
                        append("FAST ")
                    }
                    withStyle(style = SpanStyle(color = colorTextPace, fontWeight = FontWeight.Bold, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)) {
                        append("PACE")
                    }
                },
                fontSize = 24.sp
            )
        }
    }
}

// Componente reutilizável para organizar os blocos de ícone + valor + unidade
@Composable
fun MetricItem(icon: ImageVector, value: String, unit: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.Black,
            modifier = Modifier.size(32.dp)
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

@Preview(device = WearDevices.SMALL_ROUND, showSystemUi = true)
@Composable
fun DefaultPreview() {
    WearOSTemplateTheme {
        RunScreen()
    }
}