package com.ifpr.wearostemplate.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.ButtonDefaults
import androidx.wear.compose.material.Icon
import androidx.wear.compose.material.Text

@Composable
fun HomeScreen(
    onStartClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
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
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {

            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(color = colorTextFast, fontWeight = FontWeight.Bold, fontStyle = FontStyle.Italic)) {
                        append("FAST ")
                    }
                    withStyle(style = SpanStyle(color = colorTextPace, fontWeight = FontWeight.Bold, fontStyle = FontStyle.Italic)) {
                        append("PACE")
                    }
                },
                fontSize = 24.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Linha com os dois botões
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Botão de Perfil
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Button(
                        onClick = onProfileClick,
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color.Black,
                            contentColor = Color.White
                        ),
                        shape = CircleShape,
                        modifier = Modifier.size(52.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Perfil",
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "PERFIL", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                }

                // Botão de Iniciar Corrida
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Button(
                        onClick = onStartClick,
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = colorPlayButton,
                            contentColor = colorTextPace
                        ),
                        shape = CircleShape,
                        modifier = Modifier.size(52.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = "Iniciar",
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "CORRER", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}