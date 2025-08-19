package com.example.memorama

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.memorama.Card
import kotlin.random.Random

class GameViewModel : ViewModel() {
    private val _cards = mutableStateListOf<Card>()
    val cards: List<Card> get() = _cards

    private val allEmojis = listOf("🍎", "🍌", "🍇", "🍉", "🥑", "🍒", "🍍", "🥕")

    fun startGame(pairs: Int) {
        _cards.clear()
        val selected = allEmojis.shuffled().take(pairs)
        val tempCards = (selected + selected).mapIndexed { index, emoji ->
            Card(id = index, emoji = emoji)
        }.shuffled(Random(System.currentTimeMillis()))
        _cards.addAll(tempCards)
    }

    fun flipCard(card: Card) {
        val index = _cards.indexOfFirst { it.id == card.id }
        if (index == -1) return
        if (_cards[index].isFlipped || _cards[index].isMatched) return

        val flipped = _cards.filter { it.isFlipped && !it.isMatched }
        if (flipped.size == 1) {
            val first = flipped[0]
            _cards[index] = _cards[index].copy(isFlipped = true)
            if (first.emoji == _cards[index].emoji) {
                val firstIndex = _cards.indexOfFirst { it.id == first.id }
                _cards[firstIndex] = _cards[firstIndex].copy(isMatched = true)
                _cards[index] = _cards[index].copy(isMatched = true)
            } else {
                // ❌ si no son iguales, se voltean otra vez
                val firstIndex = _cards.indexOfFirst { it.id == first.id }
                _cards[firstIndex] = _cards[firstIndex].copy(isFlipped = false)
                _cards[index] = _cards[index].copy(isFlipped = false)
            }
        } else {
            _cards[index] = _cards[index].copy(isFlipped = true)
        }
    }
}
