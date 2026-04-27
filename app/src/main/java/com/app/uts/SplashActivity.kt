package com.app.uts

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AlphaAnimation
import android.view.animation.Animation
import android.view.animation.ScaleAnimation
import android.view.animation.AnimationSet
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Tampilkan halaman splash pertama (Logo UPNVJ) selama 5 detik
        showSplashPage1()

        handler.postDelayed({
            showSplashPage2()
        }, 5000)

        handler.postDelayed({
            startActivity(Intent(this, MakananActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            finish()
        }, 8000)
    }

    private fun showSplashPage1() {
        val page1 = findViewById<LinearLayout>(R.id.splash_page1)
        val page2 = findViewById<LinearLayout>(R.id.splash_page2)
        val logoImage = findViewById<ImageView>(R.id.iv_logo_upnvj)

        page1.visibility = android.view.View.VISIBLE
        page2.visibility = android.view.View.GONE

        // Animasi logo muncul
        val fadeIn = AlphaAnimation(0f, 1f).apply { duration = 800 }
        val scale = ScaleAnimation(
            0.7f, 1f, 0.7f, 1f,
            Animation.RELATIVE_TO_SELF, 0.5f,
            Animation.RELATIVE_TO_SELF, 0.5f
        ).apply { duration = 800 }

        val animSet = AnimationSet(true).apply {
            addAnimation(fadeIn)
            addAnimation(scale)
        }
        logoImage.startAnimation(animSet)
    }

    private fun showSplashPage2() {
        val page1 = findViewById<LinearLayout>(R.id.splash_page1)
        val page2 = findViewById<LinearLayout>(R.id.splash_page2)

        // Transisi fade
        val fadeOut = AlphaAnimation(1f, 0f).apply {
            duration = 400
            setAnimationListener(object : Animation.AnimationListener {
                override fun onAnimationStart(anim: Animation?) {}
                override fun onAnimationRepeat(anim: Animation?) {}
                override fun onAnimationEnd(anim: Animation?) {
                    page1.visibility = android.view.View.GONE
                    page2.visibility = android.view.View.VISIBLE
                    val fadeIn = AlphaAnimation(0f, 1f).apply { duration = 500 }
                    page2.startAnimation(fadeIn)
                }
            })
        }
        page1.startAnimation(fadeOut)
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
    }
}