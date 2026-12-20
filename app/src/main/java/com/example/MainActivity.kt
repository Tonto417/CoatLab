package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.data.billing.BillingManager
import com.example.data.local.CoatLabDatabase
import com.example.data.repository.PaintCatalogRepository
import com.example.data.repository.SavedMixRepository
import com.example.ui.CoatLabApp
import com.example.ui.CoatLabViewModel
import com.example.ui.theme.CoatLabTheme

class MainActivity : ComponentActivity() {
    private lateinit var billingManager: BillingManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )

        billingManager = BillingManager(applicationContext)
        billingManager.startConnection()

        val database = CoatLabDatabase.getInstance(applicationContext)
        val catalogRepo = PaintCatalogRepository()
        val savedRepo = SavedMixRepository(
            savedMixDao = database.savedMixDao(),
            favoriteColorDao = database.favoriteColorDao()
        )
        val viewModel = ViewModelProvider(
            this,
            CoatLabViewModel.Factory(catalogRepo, savedRepo)
        )[CoatLabViewModel::class.java]

        setContent {
            CoatLabTheme {
                CoatLabApp(
                    viewModel = viewModel,
                    billingManager = billingManager,
                    activity = this
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()
        if (::billingManager.isInitialized) {
            billingManager.queryExistingPurchases(userInitiated = false)
        }
    }

    override fun onDestroy() {
        if (::billingManager.isInitialized) {
            billingManager.endConnection()
        }
        super.onDestroy()
    }
}
