package com.example.myvibe

import android.content.Context
import android.os.Build
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.appcompat.app.AppCompatActivity
import com.example.myvibe.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        // test
        // vibButton(1000)

        binding.ms100.setOnClickListener {
            vibButton(100)
        }
        binding.ms250.setOnClickListener {
            vibButton(250)
        }
        binding.ms500.setOnClickListener {
            vibButton(500)
        }
        binding.ms1000.setOnClickListener {
            vibButton(1000)
        }

    }
    fun vibButton(vibTime: Long){
        val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager = getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
            vibratorManager.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        }

        val effect = VibrationEffect.createOneShot(vibTime, VibrationEffect.DEFAULT_AMPLITUDE)
        vibrator.vibrate(effect)
    }

}