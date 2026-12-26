package com.example.lab6.senya.fruits

import com.example.lab6.R

data class FruitItem(
    val title: String,
    val route: String,
    val icon: Int,
    val image: Int
)

val fruits = listOf(
    FruitItem(
        "Апельсин",
        "orange",
        R.drawable.ic_orange,
        R.drawable.orange
    ),
    FruitItem(
        "Банан",
        "banana",
        R.drawable.ic_banana,
        R.drawable.banana
    ),
    FruitItem(
        "Лимон",
        "lemon",
        R.drawable.ic_lemon,
        R.drawable.lemon
    )
)