package com.example.demoproduct.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage

@Composable
fun ImageViewerScreen(
    image: String?
) {

    var scale by remember {
        mutableStateOf(1f)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),

        contentAlignment = Alignment.Center
    ) {

        AsyncImage(
            model = image,
            contentDescription = null,

            contentScale = ContentScale.Fit,

            modifier = Modifier
                .fillMaxSize()

                .graphicsLayer(
                    scaleX = scale,
                    scaleY = scale
                )

                .pointerInput(Unit) {

                    detectTransformGestures { _, _, zoom, _ ->

                        scale *= zoom

                        scale = scale.coerceIn(
                            1f,
                            5f
                        )
                    }
                }
        )
    }
}