package aman.first.stop_watch

import android.os.Bundle
import android.os.CountDownTimer
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class TimerActivity : AppCompatActivity() {

    private lateinit var tvTimer: TextView
    private lateinit var etMinutes: EditText
    private lateinit var etSeconds: EditText
    private lateinit var btnStart: Button
    private lateinit var btnReset: Button

    private var countDownTimer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_timer)

        tvTimer = findViewById(R.id.tvTimer)
        etMinutes = findViewById(R.id.etMinutes)
        etSeconds = findViewById(R.id.etSeconds)
        btnStart = findViewById(R.id.btnStartTimer)
        btnReset = findViewById(R.id.btnResetTimer)

        btnStart.setOnClickListener {
            startTimer()
        }

        btnReset.setOnClickListener {
            countDownTimer?.cancel()
            tvTimer.text = "00:00"
        }
    }

    private fun startTimer() {
        val min = etMinutes.text.toString().toIntOrNull() ?: 0
        val sec = etSeconds.text.toString().toIntOrNull() ?: 0

        val totalMillis = (min * 60 + sec) * 1000L

        if (totalMillis <= 0) {
            Toast.makeText(this, "Time set karo", Toast.LENGTH_SHORT).show()
            return
        }

        // 🔹 Keyboard hide
        hideKeyboard()

        // 🔹 Clear inputs
        etMinutes.setText("")
        etSeconds.setText("")

        // 🔹 Cancel previous timer if running
        countDownTimer?.cancel()

        countDownTimer = object : CountDownTimer(totalMillis, 1000) {

            override fun onTick(millisUntilFinished: Long) {
                val minutes = (millisUntilFinished / 1000) / 60
                val seconds = (millisUntilFinished / 1000) % 60

                tvTimer.text = String.format(
                    Locale.getDefault(),
                    "%02d:%02d",
                    minutes,
                    seconds
                )
            }

            override fun onFinish() {
                tvTimer.text = "00:00"
                Toast.makeText(
                    this@TimerActivity,
                    "⏰ Timer Finished!",
                    Toast.LENGTH_LONG
                ).show()
            }
        }.start()
    }

    private fun hideKeyboard() {
        val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(etMinutes.windowToken, 0)
    }
}
