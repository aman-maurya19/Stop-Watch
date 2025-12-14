package aman.first.stop_watch

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var tvTime: TextView
    private lateinit var btnStart: Button
    private lateinit var btnPause: Button
    private lateinit var btnReset: Button
    private lateinit var countdown: Button


    private var isRunning = false
    private var startTime = 0L
    private var elapsedTime = 0L

    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvTime = findViewById(R.id.tvTime)
        btnStart = findViewById(R.id.btnStart)
        btnPause = findViewById(R.id.btnPause)
        btnReset = findViewById(R.id.btnReset)
        countdown =findViewById(R.id.btncountdown)

        countdown.setOnClickListener {
            intent = Intent(this, TimerActivity::class.java)
            startActivity(intent)
        }

        btnStart.setOnClickListener {
            if (!isRunning) {
                startTime = System.currentTimeMillis() - elapsedTime
                isRunning = true
                handler.post(updateRunnable)
            }
        }

        btnPause.setOnClickListener {
            isRunning = false
            handler.removeCallbacks(updateRunnable)
        }

        btnReset.setOnClickListener {
            isRunning = false
            handler.removeCallbacks(updateRunnable)
            elapsedTime = 0L
            tvTime.text = "00:00:00:00"
        }
    }

    private val updateRunnable = object : Runnable {
        override fun run() {
            if (isRunning) {
                elapsedTime = System.currentTimeMillis() - startTime

                val hours = elapsedTime / (1000 * 60 * 60)
                val minutes = (elapsedTime / (1000 * 60)) % 60
                val seconds = (elapsedTime / 1000) % 60
                val millis = elapsedTime % 100

                val time = String.format(
                    Locale.getDefault(),
                    "%02d:%02d:%02d:%03d",
                    hours, minutes, seconds, millis
                )

                tvTime.text = time
                handler.postDelayed(this, 10) // 10ms refresh
            }
        }
    }
}
