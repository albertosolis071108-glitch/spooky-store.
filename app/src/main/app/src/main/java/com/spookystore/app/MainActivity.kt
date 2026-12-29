package com.spookystore.app

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private var paquete = "110 diamantes - \$20"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val pantalla = LinearLayout(this)
        pantalla.orientation = 1
        pantalla.setPadding(20, 25, 20, 20)
        pantalla.setBackgroundColor(Color.rgb(15, 10, 25))

        val titulo = TextView(this)
        titulo.text = "💎 SPOOKY STORE"
        titulo.textSize = 30f
        titulo.gravity = Gravity.CENTER
        titulo.setTextColor(Color.rgb(180, 100, 255))
        pantalla.addView(titulo)

        val subtitulo = TextView(this)
        subtitulo.text = "DIAMANTES FREE FIRE"
        subtitulo.textSize = 18f
        subtitulo.gravity = Gravity.CENTER
        subtitulo.setTextColor(Color.WHITE)
        pantalla.addView(subtitulo)

        val lista = ScrollView(this)
        val paquetes = LinearLayout(this)
        paquetes.orientation = 1

        val precios = listOf(
            "110 diamantes - \$20",
            "341 diamantes - \$65",
            "572 diamantes - \$95",
            "1,166 diamantes - \$194",
            "2,398 diamantes - \$380",
            "3,564 diamantes - \$490",
            "4,796 diamantes - \$670",
            "6,160 diamantes - \$780",
            "12,330 diamantes - \$1,600",
            "18,480 diamantes - \$2,300",
            "24,640 diamantes - \$3,050",
            "30,800 diamantes - \$3,850",
            "50,446 diamantes - \$6,250"
        )

        precios.forEach { precio ->
            val boton = Button(this)
            boton.text = precio
            boton.setOnClickListener {
                paquete = precio
                Toast.makeText(this, "Paquete seleccionado", Toast.LENGTH_SHORT).show()
            }
            paquetes.addView(boton)
        }

        lista.addView(paquetes)
        pantalla.addView(lista, LinearLayout.LayoutParams(-1, 0, 1f))

        val id = EditText(this)
        id.hint = "Tu ID de Free Fire"
        id.setTextColor(Color.WHITE)
        id.setHintTextColor(Color.LTGRAY)
        pantalla.addView(id)

        val comprar = Button(this)
        comprar.text = "COMPRAR POR WHATSAPP"

        comprar.setOnClickListener {
            val mensaje = "Hola SPOOKY STORE, quiero comprar: $paquete. Mi ID Free Fire es: ${id.text}"
            val url = "https://wa.me/528146522701?text=" + Uri.encode(mensaje)
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }

        pantalla.addView(comprar)
        setContentView(pantalla)
    }
}
