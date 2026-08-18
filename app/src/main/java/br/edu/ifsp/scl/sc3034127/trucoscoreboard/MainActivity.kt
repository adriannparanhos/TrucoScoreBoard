package br.edu.ifsp.scl.sc3034127.trucoscoreboard

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var scoreA = 0
    private var scoreB = 0

    private lateinit var tvScoreA: TextView
    private lateinit var tvScoreB: TextView
    private lateinit var tvAlert: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvScoreA = findViewById(R.id.tvScoreA)
        tvScoreB = findViewById(R.id.tvScoreB)
        tvAlert = findViewById(R.id.tvAlert)

        val btnPlus1A = findViewById<Button>(R.id.btnPlus1A)
        val btnPlus3A = findViewById<Button>(R.id.btnPlus3A)
        val btnPlus1B = findViewById<Button>(R.id.btnPlus1B)
        val btnPlus3B = findViewById<Button>(R.id.btnPlus3B)
        val btnReset = findViewById<Button>(R.id.btnReset)

        btnPlus1A.setOnClickListener {
            addPointsA(1)
        }
        btnPlus3A.setOnClickListener {
            addPointsA(3)
        }

        btnPlus1B.setOnClickListener {
            addPointsB(1)
        }
        btnPlus3B.setOnClickListener {
            addPointsB(3)
        }

        btnReset.setOnClickListener {
            scoreA = 0
            scoreB = 0
            updateScreen()
        }
    }

    private fun addPointsA(points: Int) {
        if (scoreA < 12 && scoreB < 12) {
            scoreA += points
            if (scoreA > 12) scoreA = 12
            updateScreen()
        }
    }

    private fun addPointsB(points: Int) {
        if (scoreA < 12 && scoreB < 12) {
            scoreB += points
            if (scoreB > 12) scoreB = 12
            updateScreen()
        }
    }

    private fun updateScreen() {
        tvScoreA.text = scoreA.toString()
        tvScoreB.text = scoreB.toString()

        when {
            scoreA == 12 -> {
                tvAlert.text = "Equipe A Venceu!"
                tvAlert.setTextColor(Color.GREEN)
            }
            scoreB == 12 -> {
                tvAlert.text = "Equipe B Venceu!"
                tvAlert.setTextColor(Color.GREEN)
            }
            scoreA == 11 && scoreB == 11 -> {
                tvAlert.text = "Mão de 11 para ambas as equipes!"
                tvAlert.setTextColor(Color.RED)
            }
            scoreA == 11 -> {
                tvAlert.text = "Atenção: Mão de 11 - Equipe A!"
                tvAlert.setTextColor(Color.RED)
            }
            scoreB == 11 -> {
                tvAlert.text = "Atenção: Mão de 11 - Equipe B!"
                tvAlert.setTextColor(Color.RED)
            }
            else -> {
                tvAlert.text = ""
            }
        }
    }
}