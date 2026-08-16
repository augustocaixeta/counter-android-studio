package com.github.augustocaixeta

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.github.augustocaixeta.databinding.ActivityMainBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar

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
        binding.buttonReset.setOnClickListener {
            showResetDialog()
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

    private fun resetCounter() {
        counter = MINIMUM_VALUE
        refreshScreen()
    }

    private fun refreshScreen() {
        binding.textCounter.text = counter.toString()
        binding.textCounter.contentDescription = getString(R.string.cd_counter_value, counter)
        binding.buttonDecrease.isEnabled = counter > MINIMUM_VALUE
        binding.buttonReset.isEnabled = counter > MINIMUM_VALUE
    }

    private fun showResetDialog() {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.reset_dialog_title)
            .setMessage(getString(R.string.reset_dialog_message, counter))
            .setNegativeButton(R.string.cancel, null)
            .setPositiveButton(R.string.reset_dialog_confirm) { _, _ ->
                resetCounter()
                Snackbar.make(binding.root, R.string.counter_reset, Snackbar.LENGTH_SHORT).show()
            }
            .show()
    }

    private companion object {
        const val MINIMUM_VALUE = 0
    }
}
