package com.portfoliocompass.ui.activities

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import com.portfoliocompass.repository.AuthRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@SuppressLint("CustomSplashScreen")
@AndroidEntryPoint
class SplashActivity : AppCompatActivity() {

    @Inject lateinit var authRepo: AuthRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        val splash = installSplashScreen()
        super.onCreate(savedInstanceState)

        var isReady = false
        splash.setKeepOnScreenCondition { !isReady }

        lifecycleScope.launch {
            val loggedIn = authRepo.isLoggedIn()
            isReady = true
            val target = if (loggedIn) MainActivity::class.java else AuthActivity::class.java
            startActivity(Intent(this@SplashActivity, target))
            finish()
        }
    }
}
