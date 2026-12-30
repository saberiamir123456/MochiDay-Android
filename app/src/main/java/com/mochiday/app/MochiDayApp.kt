package com.mochiday.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mochiday.app.data.MochiViewModel
import com.mochiday.app.ui.theme.MochiDayTheme

@Composable
fun MochiDayApp(
    mochiViewModel: MochiViewModel = viewModel()
) {
    val settings by mochiViewModel.settings.collectAsState()

    MochiDayTheme(
        darkTheme = settings.isDarkMode
    ) {
        MochiDayContent(
            viewModel = mochiViewModel,
            isPersian = settings.language == "fa"
        )
    }
}
