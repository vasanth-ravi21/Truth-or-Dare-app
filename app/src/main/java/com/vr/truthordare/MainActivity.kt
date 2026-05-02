package com.vr.truthordare

import android.content.Intent
import android.os.Bundle
import android.view.animation.DecelerateInterpolator
import android.view.animation.RotateAnimation
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var wheel: ImageView
    private lateinit var spinButton: Button
    private var currentRotation = 0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        wheel = findViewById(R.id.ivWheel)
        spinButton = findViewById(R.id.btnSpin)

        spinButton.setOnClickListener {
            spinWheel()
        }
    }

    private fun spinWheel() {
        val randomDegree = Random.nextInt(720, 1440)
        val finalDegree = currentRotation + randomDegree

        val rotate = RotateAnimation(
            currentRotation,
            finalDegree.toFloat(),
            RotateAnimation.RELATIVE_TO_SELF, 0.5f,
            RotateAnimation.RELATIVE_TO_SELF, 0.5f
        )

        rotate.duration = 3000
        rotate.fillAfter = true
        rotate.interpolator = DecelerateInterpolator()

        rotate.setAnimationListener(object : android.view.animation.Animation.AnimationListener {
            override fun onAnimationStart(animation: android.view.animation.Animation?) {}

            override fun onAnimationEnd(animation: android.view.animation.Animation?) {

                val normalizedAngle = (360 - (finalDegree % 360)) % 360
                val type = if (normalizedAngle < 180) "TRUTH" else "DARE"

                val intent = Intent(this@MainActivity, ResultActivity::class.java)
                intent.putExtra("TYPE", type)
                startActivity(intent)

                currentRotation = finalDegree % 360
            }

            override fun onAnimationRepeat(animation: android.view.animation.Animation?) {}
        })

        wheel.startAnimation(rotate)
    }
}
