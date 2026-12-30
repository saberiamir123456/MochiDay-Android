package com.mochiday.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mochiday.app.data.MochiViewModel
import com.mochiday.app.notifications.NotificationHelper

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        NotificationHelper.createChannel(this)

        setContent {
            val mochiViewModel: MochiViewModel = viewModel()

            MochiDayApp(
                mochiViewModel = mochiViewModel
            )
        }
    }
}
