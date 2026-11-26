package com.maysasantos.carterinhadigital.app

import android.app.Application
import com.maysasantos.carterinhadigital.app.di.AppContainer
import com.maysasantos.carterinhadigital.app.di.DefaultAppContainer

class CarteirinhaApplication : Application() {
    val container: AppContainer by lazy {
        DefaultAppContainer()
    }
}