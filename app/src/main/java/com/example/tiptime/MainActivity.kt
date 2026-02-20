package com.example.tiptime

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tiptime.databinding.ActivityMainBinding
import com.google.android.material.snackbar.BaseTransientBottomBar
import com.google.android.material.snackbar.Snackbar
import kotlin.math.floor

class MainActivity : AppCompatActivity() {
    private var total: Double = 0.0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()

        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        total = savedInstanceState?.getDouble("total") ?: 0.0
        binding.resultTv.text = total.toString()
        binding.calculateBtn.setOnClickListener {

            val cost = binding.costEt.text.toString().toDouble()

            val checkedRB = binding.group.checkedRadioButtonId
            val tip = when (checkedRB) {
                R.id.amazing_rb -> 0.2
                R.id.good_rb -> 0.18
                else -> 0.15
            }

            total = cost * tip

            if (binding.roundTipSwitch.isChecked)
                total = floor(total)

            binding.resultTv.text = "$$total"

            Snackbar.make(
                binding.root,
                "Reset Everything",
                BaseTransientBottomBar.LENGTH_INDEFINITE
            )
                .setAction("Proceed") {
                    binding.costEt.text?.clear()
                    binding.group.check(R.id.amazing_rb)
                    binding.roundTipSwitch.isChecked = true
                    binding.resultTv.text = "Tip Amount"
                }
                .show()

        }

    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putDouble("total", total)
    }
}
