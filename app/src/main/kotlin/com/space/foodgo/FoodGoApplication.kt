package com.space.foodgo

import android.app.Application
import com.space.data.local.di.databaseModule
import com.space.data.local.di.repositoryModule
import com.space.data.local.di.useCaseModule
import com.space.presentation.di.cartModule
import com.space.presentation.di.menuModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class FoodGoApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@FoodGoApplication)
            modules(
                databaseModule,
                repositoryModule,
                useCaseModule,
                menuModule,
                cartModule
            )
        }
    }
}