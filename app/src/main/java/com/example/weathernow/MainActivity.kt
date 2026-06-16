package com.example.weathernow

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.EditText
import android.widget.Button
import android.widget.TextView
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject
import android.content.pm.PackageManager

class MainActivity : AppCompatActivity() {

    lateinit var textoResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        textoResultado = findViewById(R.id.textoResultado)

        val botaoLocalizacao = findViewById<Button>(R.id.botaoLocalizacao)
        val inputCidade = findViewById<EditText>(R.id.inputCidade)
        val botaoBuscar = findViewById<Button>(R.id.botaoBuscar)
        // val textoResultado = findViewById<TextView>(R.id.textoResultado)

        botaoLocalizacao.setOnClickListener {

            if (checkSelfPermission(android.Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {

                textoResultado.text = "Permissão já concedida!"
                obterLocalizacao()

            } else {
                textoResultado.text = "Precisamos da sua localização para buscar o clima automaticamente"

                requestPermissions(
                    arrayOf(android.Manifest.permission.ACCESS_FINE_LOCATION),
                    1
                )
            }
        }


        botaoBuscar.setOnClickListener {

            val cidade = inputCidade.text.toString()

            if (cidade.isBlank()) {
                textoResultado.text = "Digite uma cidade"
                return@setOnClickListener
            }

            textoResultado.text = "Consultando..."
            consultarClima(cidade)
        }
    }

    fun consultarClima(cidade: String) {

        val url = "https://wttr.in/$cidade?format=j1"

        val queue = Volley.newRequestQueue(this)

        val request = StringRequest(
            Request.Method.GET,
            url,
            { response ->

                val json = JSONObject(response)

                val current = json.getJSONArray("current_condition").getJSONObject(0)

                val tempAtual = current.getString("temp_C")
                val sensacao = current.getString("FeelsLikeC")
                val umidade = current.getString("humidity")
                val vento = current.getString("windspeedKmph")

                val descricao = current
                    .getJSONArray("weatherDesc")
                    .getJSONObject(0)
                    .getString("value")

                val icone = when {
                    descricao.contains("sun", true) -> "☀️"
                    descricao.contains("rain", true) -> "🌧"
                    descricao.contains("cloud", true) -> "☁️"
                    descricao.contains("storm", true) -> "⛈"
                    else -> "🌤"
                }

                val weather = json.getJSONArray("weather").getJSONObject(0)

                val tempMin = weather.getString("mintempC")
                val tempMax = weather.getString("maxtempC")

                val resultado = """
                    
                    🌡 Atual: $tempAtual °C
                    🤔 Sensação: $sensacao °C
                    
                    📈 Máx: $tempMax °C
                    📉 Mín: $tempMin °C
                    
                    $icone $descricao
                    💧 Umidade: $umidade%
                    🌬 Vento: $vento km/h
                    
                """.trimIndent()

                textoResultado.text = resultado

            },
            {
                textoResultado.text = "Erro ao consultar API"
            }
        )

        queue.add(request)
    }

    fun obterLocalizacao() {
        textoResultado.text = "Obtendo localização..."

        // Simulação de localização (cidade fixa)
        val cidade = "Muriae"

        consultarClima(cidade)
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == 1) {

            if (grantResults.isNotEmpty() &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                textoResultado.text = "Permissão concedida!"
                obterLocalizacao()

            } else {
                textoResultado.text = "Permissão negada. Você ainda pode digitar a cidade manualmente."
            }
        }
    }
}