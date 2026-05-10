package com.example.demoproduct.screens
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Text
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.demoproduct.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    navController: NavController
) {

    // LOGO ANIMATION
    val logoScale = remember {
        Animatable(0.5f)
    }

    val logoAlpha = remember {
        Animatable(0f)
    }

    // TEXT VISIBILITY
    var showText by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(true) {

        // LOGO APPEAR
        logoScale.animateTo(
            targetValue = 1f,

            animationSpec = tween(
                durationMillis = 1200,
                easing = FastOutSlowInEasing
            )
        )

        logoAlpha.animateTo(
            targetValue = 1f,

            animationSpec = tween(
                durationMillis = 1200
            )
        )

        // DELAY BEFORE TEXT
        delay(500)

        showText = true

        // WAIT BEFORE NAVIGATION
        delay(2200)

        navController.navigate("login") {

            popUpTo("splash") {
                inclusive = true
            }
        }
    }

    Column(
        modifier = Modifier
            .background(Color.White)
            .fillMaxSize(),

        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // LOGO
        Image(
            painter = painterResource(
                id = R.drawable.logo
            ),

            contentDescription = "Logo",

            modifier = Modifier
                .size(190.dp)
                .scale(logoScale.value)
                .alpha(logoAlpha.value)
        )

        Spacer(modifier = Modifier.height(18.dp))

        // TEXT ANIMATION
        AnimatedVisibility(
            visible = showText,

            enter = fadeIn(
                animationSpec = tween(1200)
            ) + slideInVertically(
                initialOffsetY = { 40 },
                animationSpec = tween(1200)
            )
        ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "PODO RUKUN GROUP",

                    fontSize = 30.sp,

                    fontWeight = FontWeight.Bold,

                    color = Color(0xFFB71C1C)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Real Estate & Developer",

                    fontSize = 16.sp,

                    color = Color(0xFFB71C1C)
                )
            }
        }
    }
}