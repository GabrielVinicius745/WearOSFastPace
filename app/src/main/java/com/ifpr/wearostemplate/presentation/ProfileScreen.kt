package com.ifpr.wearostemplate.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Route
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Icon
import androidx.wear.compose.material.Text

@Composable
fun ProfileScreen() {
    val colorTopBg = Color(0xFF2C5234)
    val colorBottomBg = Color(0xFF5A9E74)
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
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(top = 26.dp, bottom = 40.dp, start = 16.dp, end = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Ícone do Usuário
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color.Black, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Usuário",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Nome do Usuário
            Text(
                text = "Atleta IFPR",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Text(
                text = "Total percorrido: 124 km",
                color = colorTextPace,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Título do Histórico
            Text(
                text = "HISTÓRICO",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Lista de Corridas Fictícias (Mocadas para o Banco de Dados)
            RunHistoryItem(date = "Hoje", distance = "5.4 km", time = "28:15")
            Spacer(modifier = Modifier.height(8.dp))
            RunHistoryItem(date = "Ontem", distance = "3.2 km", time = "16:40")
            Spacer(modifier = Modifier.height(8.dp))
            RunHistoryItem(date = "12 Ago", distance = "10.0 km", time = "55:10")
        }
    }
}

// Componente visual para cada item da lista de histórico
@Composable
fun RunHistoryItem(date: String, distance: String, time: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black.copy(alpha = 0.4f), shape = CircleShape)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(text = date, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Text(text = time, color = Color.White.copy(alpha = 0.7f), fontSize = 10.sp)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = distance, color = Color(0xFF86E041), fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }
    }
}