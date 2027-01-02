package com.example.capstonefilm

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.example.capstonefilm.ui.home.HomeFragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.play.core.splitinstall.SplitInstallManager
import com.google.android.play.core.splitinstall.SplitInstallManagerFactory
import com.google.android.play.core.splitinstall.SplitInstallRequest
import com.google.android.play.core.splitinstall.SplitInstallStateUpdatedListener
import com.google.android.play.core.splitinstall.model.SplitInstallSessionStatus

class MainActivity : AppCompatActivity() {

    private lateinit var splitInstallManager: SplitInstallManager

    private val splitInstallListener = SplitInstallStateUpdatedListener { state ->
        when (state.status()) {
            SplitInstallSessionStatus.INSTALLED -> showFavoriteFragment()
            SplitInstallSessionStatus.FAILED ->
                Toast.makeText(
                    this,
                    "Gagal memasang modul Favorit (kode: ${state.errorCode()})",
                    Toast.LENGTH_LONG
                ).show()
            else -> Unit
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        splitInstallManager = SplitInstallManagerFactory.create(this)
        splitInstallManager.registerListener(splitInstallListener)

        if (savedInstanceState == null) {
            showHomeFragment()
        }

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_favorite -> {
                    showFavoriteModule()
                    true
                }
                else -> {
                    showHomeFragment()
                    true
                }
            }
        }
    }

    override fun onDestroy() {
        splitInstallManager.unregisterListener(splitInstallListener)
        super.onDestroy()
    }

    // Pindah tab: buang dulu semua back stack (mis. Detail) supaya tidak
    // menumpuk dua layar saat back ditekan. Transaksi tab TIDAK masuk
    // back stack.
    private fun clearBackStack() {
        supportFragmentManager.popBackStack(
            null,
            FragmentManager.POP_BACK_STACK_INCLUSIVE
        )
    }

    private fun showHomeFragment() {
        clearBackStack()
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, HomeFragment())
            .commit()
    }

    private fun showFavoriteModule() {
        clearBackStack()
        if (splitInstallManager.installedModules.contains("favorites")) {
            showFavoriteFragment()
        } else {
            val request = SplitInstallRequest.newBuilder()
                .addModule("favorites")
                .build()
            splitInstallManager.startInstall(request)
                .addOnFailureListener { e ->
                    Toast.makeText(
                        this,
                        "Modul Favorit belum terpasang: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
        }
    }

    // :app tidak boleh mengimpor FavoriteFragment secara langsung
    // (itu akan membuat :app bergantung lagi pada :favorites).
    // Fragment dimuat lewat refleksi setelah modul terpasang.
    private fun showFavoriteFragment() {
        try {
            val clazz = Class.forName(
                "com.example.capstonefilm.favorites.ui.FavoriteFragment"
            )
            val fragment = clazz.getDeclaredConstructor().newInstance() as Fragment
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit()
        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Tidak bisa membuka Favorit: ${e.message}",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
