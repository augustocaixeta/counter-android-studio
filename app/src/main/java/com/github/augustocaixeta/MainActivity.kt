package com.github.augustocaixeta

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.github.augustocaixeta.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var counter = MINIMUM_VALUE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setUpListeners()
        refreshScreen()
    }

    private fun setUpListeners() {
        binding.buttonIncrease.setOnClickListener {
            increaseCounter()
        }
        binding.buttonDecrease.setOnClickListener {
            decreaseCounter()
        }
    }

    private fun increaseCounter() {
        counter++
        refreshScreen()
    }

    private fun decreaseCounter() {
        if (counter == MINIMUM_VALUE) {
            return
        }

        counter--
        refreshScreen()
    }

    private fun refreshScreen() {
        binding.textCounter.text = counter.toString()
        binding.textCounter.contentDescription = getString(R.string.cd_counter_value, counter)
        binding.buttonDecrease.isEnabled = counter > MINIMUM_VALUE
    }

    private companion object {
        const val MINIMUM_VALUE = 0
    }
}
