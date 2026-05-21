package com.example.almacenamientoexterno

import android.content.Context
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.almacenamientoexterno.databinding.ActivityMainBinding
import java.io.File

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val FILE_NAME = "mi_archivo_externo.txt"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mostrarRutaArchivo()

        binding.btnGuardarExterno.setOnClickListener {
            guardarArchivoExterno()
        }

        binding.btnCargarExterno.setOnClickListener {
            cargarArchivoExterno()
        }
    }

    private fun guardarArchivoExterno() {
        val texto = binding.etTexto.text.toString()

        if (texto.isEmpty()) {
            Toast.makeText(this, "Ingrese texto para guardar", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val archivoExterno = File(getExternalFilesDir(null), FILE_NAME)

            archivoExterno.writeText(texto)

            Toast.makeText(
                this,
                "Archivo guardado exitosamente en:\n${archivoExterno.absolutePath}",
                Toast.LENGTH_LONG
            ).show()

            binding.etTexto.text?.clear()
            mostrarRutaArchivo()

        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Error al guardar: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun cargarArchivoExterno() {
        try {
            val archivoExterno = File(getExternalFilesDir(null), FILE_NAME)

            if (!archivoExterno.exists()) {
                Toast.makeText(this, "El archivo no existe aún", Toast.LENGTH_SHORT).show()
                return
            }

            val contenido = archivoExterno.readText()
            binding.etTexto.setText(contenido)

            Toast.makeText(
                this,
                "Archivo cargado exitosamente",
                Toast.LENGTH_SHORT
            ).show()

        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Error al cargar: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun mostrarRutaArchivo() {
        val archivoExterno = File(getExternalFilesDir(null), FILE_NAME)
        binding.tvRuta.text = "Ruta del archivo: ${archivoExterno.absolutePath}"
    }
}