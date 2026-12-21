package com.mtfuji.sakura.home

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import org.koin.androidx.compose.koinViewModel

@Serializable object HomeRoute

fun NavGraphBuilder.homeRoute(
    onEnterClicked: () -> Unit
) {
    composable<HomeRoute> {
        HomeRoute(onEnterClicked)
    }
}

@Composable
fun HomeRoute(
    onEnterClicked: () -> Unit,
    viewModel: HomeViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    Log.e("seiji", "uiState: $uiState")
    HomeScreen(
        onEnterClicked = onEnterClicked
    )
}
