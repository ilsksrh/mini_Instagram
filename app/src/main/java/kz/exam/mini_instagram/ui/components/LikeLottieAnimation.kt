package kz.exam.mini_instagram.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.rememberLottieComposition
import kotlinx.coroutines.delay
import kz.exam.mini_instagram.R

@Composable
fun LikeLottieAnimation(
    modifier: Modifier = Modifier,
    onAnimationEnd: () -> Unit
) {
    val composition by rememberLottieComposition(
        LottieCompositionSpec.RawRes(R.raw.like_animation)
    )

    LaunchedEffect(Unit) {
        delay(900)
        onAnimationEnd()
    }

    LottieAnimation(
        composition = composition,
        iterations = 1,
        modifier = modifier.size(350.dp)
    )
}
