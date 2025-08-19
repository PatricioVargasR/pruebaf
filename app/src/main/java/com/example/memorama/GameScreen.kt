package com.example.memorama

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.memorama.GameViewModel
import com.example.memorama.Card

@Composable
fun GameScreen(viewModel: GameViewModel = viewModel()) {
    var level by remember { mutableStateOf<Int?>(null) }

    if (level == null) {
        DifficultySelector { selectedLevel ->
            level = selectedLevel
            viewModel.startGame(selectedLevel)
        }
    } else {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 🔹 Botones de control arriba
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { viewModel.startGame(level!!) },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
                ) {
                    Text("🔄 Reiniciar")
                }
                Button(
                    onClick = { level = null },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                ) {
                    Text("⬅ Volver")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 🔹 Tablero del memorama
            GameBoard(viewModel)
        }
    }
}

@Composable
fun DifficultySelector(onSelect: (Int) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "🎮 Selecciona dificultad",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = { onSelect(4) },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) { Text("Fácil (4 pares)") }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = { onSelect(6) },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
        ) { Text("Medio (6 pares)") }
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            onClick = { onSelect(8) },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
        ) { Text("Difícil (8 pares)") }
    }
}

@Composable
fun GameBoard(viewModel: GameViewModel) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(4),
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        items(viewModel.cards, key = { it.id }) { card ->
            CardItem(card = card, onClick = { viewModel.flipCard(card) })
        }
    }
}


@Composable
fun CardItem(card: Card, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(100.dp)
            .border(
                width = 3.dp,
                color = if (card.isMatched) MaterialTheme.colorScheme.secondary
                else MaterialTheme.colorScheme.primary
            )
            .clickable { onClick() }
            .padding(4.dp),
        contentAlignment = Alignment.Center
    ) {
        if (card.isFlipped || card.isMatched) {
            Text(
                text = card.emoji,
                style = MaterialTheme.typography.headlineLarge
            )
        } else {
            Text(
                text = "❓",
                style = MaterialTheme.typography.headlineLarge
            )
        }
    }
}
