package com.example.drinksapplication.presentation.screens.HomeScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreenCategories (
    selectedCategory: String,
    onCategorySelected: (String) -> Unit
) {

    val categories = listOf(
        "All Drinks",
        "Soft Drinks",
        "Alcoholic",
        "Non-Alcoholic",
        "Juices",

    )

    LazyRow(
        modifier = Modifier.padding(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(space = 8.dp)
    ) {

        items(items = categories) { Category ->
            CategoryChip(
                text = Category, isSelected = Category == selectedCategory,
                onSelected = { onCategorySelected(Category) })
        }
    }
}
