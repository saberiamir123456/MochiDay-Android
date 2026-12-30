
package com.mochiday.app.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable

@Composable
fun ScreenTransition(
    targetState: String,
    content: @Composable (String) -> Unit
) {
    AnimatedContent(
        targetState = targetState,
        transitionSpec = {
            (
                fadeIn() +
                    slideInHorizontally(
                        initialOffsetX = { it / 12 }
                    )
            ).togetherWith(
                fadeOut() +
                    slideOutHorizontally(
                        targetOffsetX = { -it / 12 }
                    )
            )
        },
        label = "screen_transition",
        content = content
    )
}
