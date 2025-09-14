package com.example.splashnews.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.splashnews.R
import com.example.splashnews.data.LandingPageResponse

@Composable
fun LandingPage(
    modifier: Modifier = Modifier,
    response: LandingPageResponse,
) {
    Column {
        Image(
            modifier = modifier
                .fillMaxWidth()
                .fillMaxHeight(0.5f),
            painter = painterResource(id = response.image),
            contentDescription = null,
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = modifier.height(16.dp))
        Text(
            text = response.title,
            modifier = modifier.padding(horizontal = 30.dp),
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = response.description,
            modifier = modifier.padding(horizontal = 30.dp),
            style = MaterialTheme.typography.bodyLarge
        )

    }


}

@Composable
fun Text() {
    TODO("Not yet implemented")
}