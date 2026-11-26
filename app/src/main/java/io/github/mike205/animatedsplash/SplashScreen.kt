package io.github.mike205.animatedsplash

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun LogoMark(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(36.dp)) {
        val u = size.width / 36f

        drawRect(color, Offset(0f, 0f), Size(16f * u, 36f * u)) // tall bar
        drawRect(color, Offset(20f * u, 0f), Size(16f * u, 16f * u)) // top square
        drawRect(color, Offset(20f * u, 20f * u), Size(16f * u, 16f * u)) // bottom square
    }
}

@Composable
fun SplashScreen() {
    val rotation = remember { Animatable(0f) }
    val scale = remember { Animatable(1f) }

    var revealed by remember { mutableStateOf(false) }

    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary

    val gradientAlpha by animateFloatAsState(
        targetValue = if (revealed) 1f else 0f,
        animationSpec = tween(durationMillis = 500),
        label = "gradientAlpha"
    )

    val logoMarkColor by animateColorAsState(
        targetValue = if (revealed) Color.White else primary,
        animationSpec = tween(durationMillis = 1000),
        label = "logoMarkColor"
    )

    LaunchedEffect(Unit) {
        val spec = tween<Float>(durationMillis = 400, easing = FastOutSlowInEasing)

        delay(100.milliseconds)

        coroutineScope {
            launch { rotation.animateTo(45f, spec) }
            launch { scale.animateTo(2f, spec) }
        }

        delay(100.milliseconds)

        coroutineScope {
            launch { rotation.animateTo(0f, spec) }
            launch { scale.animateTo(1f, spec) }
        }

        delay(200.milliseconds)
        revealed = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Color.Black
            )
            .drawBehind {
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            primary,
                            secondary
                        ),
                        start = Offset(
                            0f,
                            0f
                        ),
                        end = Offset(
                            size.width * 0.4f,
                            size.height
                        )
                    ),
                    alpha = gradientAlpha
                )
            },
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            LogoMark(
                color = logoMarkColor,
                modifier = Modifier.graphicsLayer(
                    rotationZ = rotation.value,
                    scaleX = scale.value,
                    scaleY = scale.value
                )
            )

            AnimatedVisibility(
                visible = revealed,
                enter = expandHorizontally(
                    animationSpec = tween(600, easing = FastOutSlowInEasing),
                    expandFrom = Alignment.Start
                ) + fadeIn(tween(600))
            ) {
                Text(
                    text = "Hello",
                    style = MaterialTheme.typography.displayMedium.copy(
                        color = Color.White,
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Bold,
                    ),
                    modifier = Modifier.padding(start = 11.dp)
                )
            }
        }
    }
}

@Preview(widthDp = 393, heightDp = 852)
@Composable
private fun SplashScreenPreview() {
    SplashScreen()
}