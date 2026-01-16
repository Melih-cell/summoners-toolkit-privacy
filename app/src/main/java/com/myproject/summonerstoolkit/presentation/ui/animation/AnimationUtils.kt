package com.myproject.summonerstoolkit.presentation.ui.animation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavBackStackEntry

/**
 * Animation durations in milliseconds
 */
object AnimationDuration {
    const val INSTANT = 0
    const val FAST = 150
    const val NORMAL = 300
    const val SLOW = 500
    const val VERY_SLOW = 700
}

/**
 * Standard animation specs for consistent UI
 */
object AnimationSpecs {
    val defaultTween = tween<Float>(
        durationMillis = AnimationDuration.NORMAL,
        easing = FastOutSlowInEasing
    )

    val fastTween = tween<Float>(
        durationMillis = AnimationDuration.FAST,
        easing = FastOutSlowInEasing
    )

    val slowTween = tween<Float>(
        durationMillis = AnimationDuration.SLOW,
        easing = LinearOutSlowInEasing
    )

    val bounceSpring = spring<Float>(
        dampingRatio = Spring.DampingRatioMediumBouncy,
        stiffness = Spring.StiffnessLow
    )

    val stiffSpring = spring<Float>(
        dampingRatio = Spring.DampingRatioNoBouncy,
        stiffness = Spring.StiffnessMedium
    )
}

/**
 * Navigation transition animations
 */
object NavTransitions {

    fun slideInFromRight(): EnterTransition {
        return slideInHorizontally(
            initialOffsetX = { fullWidth -> fullWidth },
            animationSpec = tween(AnimationDuration.NORMAL, easing = FastOutSlowInEasing)
        ) + fadeIn(animationSpec = tween(AnimationDuration.NORMAL))
    }

    fun slideOutToLeft(): ExitTransition {
        return slideOutHorizontally(
            targetOffsetX = { fullWidth -> -fullWidth / 3 },
            animationSpec = tween(AnimationDuration.NORMAL, easing = FastOutSlowInEasing)
        ) + fadeOut(animationSpec = tween(AnimationDuration.FAST))
    }

    fun slideInFromLeft(): EnterTransition {
        return slideInHorizontally(
            initialOffsetX = { fullWidth -> -fullWidth },
            animationSpec = tween(AnimationDuration.NORMAL, easing = FastOutSlowInEasing)
        ) + fadeIn(animationSpec = tween(AnimationDuration.NORMAL))
    }

    fun slideOutToRight(): ExitTransition {
        return slideOutHorizontally(
            targetOffsetX = { fullWidth -> fullWidth },
            animationSpec = tween(AnimationDuration.NORMAL, easing = FastOutSlowInEasing)
        ) + fadeOut(animationSpec = tween(AnimationDuration.FAST))
    }

    fun slideInFromBottom(): EnterTransition {
        return slideInVertically(
            initialOffsetY = { fullHeight -> fullHeight },
            animationSpec = tween(AnimationDuration.NORMAL, easing = FastOutSlowInEasing)
        ) + fadeIn(animationSpec = tween(AnimationDuration.NORMAL))
    }

    fun slideOutToBottom(): ExitTransition {
        return slideOutVertically(
            targetOffsetY = { fullHeight -> fullHeight },
            animationSpec = tween(AnimationDuration.NORMAL, easing = FastOutSlowInEasing)
        ) + fadeOut(animationSpec = tween(AnimationDuration.FAST))
    }

    fun scaleIn(): EnterTransition {
        return scaleIn(
            initialScale = 0.9f,
            animationSpec = tween(AnimationDuration.NORMAL, easing = FastOutSlowInEasing)
        ) + fadeIn(animationSpec = tween(AnimationDuration.NORMAL))
    }

    fun scaleOut(): ExitTransition {
        return scaleOut(
            targetScale = 0.9f,
            animationSpec = tween(AnimationDuration.FAST, easing = FastOutSlowInEasing)
        ) + fadeOut(animationSpec = tween(AnimationDuration.FAST))
    }
}

/**
 * Extension function to add parallax scrolling effect to items
 */
fun Modifier.parallaxEffect(
    scrollState: LazyListState,
    itemIndex: Int,
    parallaxFactor: Float = 0.5f
): Modifier = composed {
    val offset by remember {
        derivedStateOf {
            val layoutInfo = scrollState.layoutInfo
            val visibleItem = layoutInfo.visibleItemsInfo.find { it.index == itemIndex }
            visibleItem?.let { item ->
                val center = layoutInfo.viewportEndOffset / 2
                val itemCenter = item.offset + item.size / 2
                (center - itemCenter) * parallaxFactor
            } ?: 0f
        }
    }

    this.graphicsLayer {
        translationY = offset
    }
}

/**
 * Extension function to add press animation effect
 */
@Composable
fun Modifier.pressEffect(isPressed: Boolean): Modifier {
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1f,
        animationSpec = tween(durationMillis = 100),
        label = "press_scale"
    )

    return this.graphicsLayer {
        scaleX = scale
        scaleY = scale
    }
}

/**
 * Extension function to add shimmer loading effect
 */
fun Modifier.shimmerEffect(
    isLoading: Boolean,
    shimmerColor: Color = Color.White.copy(alpha = 0.3f)
): Modifier = composed {
    if (isLoading) {
        drawWithContent {
            drawContent()
            drawRect(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color.Transparent,
                        shimmerColor,
                        Color.Transparent
                    )
                ),
                blendMode = BlendMode.Overlay
            )
        }
    } else {
        this
    }
}

/**
 * Extension function to add elevation animation
 */
@Composable
fun animatedElevation(
    isElevated: Boolean,
    defaultElevation: Dp = 0.dp,
    targetElevation: Dp = 8.dp
): Dp {
    val elevation by animateDpAsState(
        targetValue = if (isElevated) targetElevation else defaultElevation,
        animationSpec = tween(durationMillis = AnimationDuration.FAST),
        label = "elevation"
    )
    return elevation
}

/**
 * Staggered animation delay calculator for list items
 */
fun getStaggeredDelay(index: Int, baseDelay: Long = 50L, maxDelay: Long = 500L): Long {
    return (index * baseDelay).coerceAtMost(maxDelay)
}
