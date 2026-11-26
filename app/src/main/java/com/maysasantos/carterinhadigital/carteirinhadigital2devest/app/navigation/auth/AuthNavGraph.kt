package com.maysasantos.carterinhadigital.app.navigation.auth

import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.maysasantos.carterinhadigital.app.navigation.GraphRoutes
import com.maysasantos.carterinhadigital.feature.login.domain.model.UsuarioLogado
import com.maysasantos.carterinhadigital.feature.login.domain.repository.LoginRepository
import com.maysasantos.carterinhadigital.feature.login.presentation.LoginViewModel
import com.maysasantos.carterinhadigital.feature.login.presentation.factory.LoginViewModelFactory
import com.maysasantos.carterinhadigital.feature.login.presentation.screen.LoginScreen

fun NavGraphBuilder.authNavGraph(
    loginRepository: LoginRepository,
    onLoginSucesso: (UsuarioLogado) -> Unit
) {
    navigation(
        startDestination = AuthRoutes.LOGIN,
        route = GraphRoutes.AUTH
    ) {
        composable(route = AuthRoutes.LOGIN) {
            val factory = remember(loginRepository) {
                LoginViewModelFactory(
                    repository = loginRepository
                )
            }

            val loginViewModel: LoginViewModel = viewModel(
                factory = factory
            )

            LoginScreen(
                viewModel = loginViewModel,
                onLoginSucesso = onLoginSucesso
            )
        }
    }
}