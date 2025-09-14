package com.example.splashnews.presentation


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.splashnews.ui.theme.Gray


@Composable
fun PageIndicator(
    currentPage: Int,
    modifier: Modifier,
    pageSize: Int,
    selectedColor: Color = MaterialTheme.colorScheme.primary,
    unselectedColor: Color = Gray,
) {
    Row(
         modifier = modifier,
         horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        repeat(pageSize) { index ->
            Box(modifier = modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(
                    if(index == currentPage)
                        selectedColor
                    else
                        unselectedColor
                )
            )
        }
    }

}