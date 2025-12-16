package com.example.practica1

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Context
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {
    
    private lateinit var textViewWelcome: TextView
    private lateinit var editTextName: TextInputEditText
    private lateinit var textInputLayout: TextInputLayout
    private lateinit var buttonGreet: MaterialButton
    private lateinit var buttonReset: MaterialButton
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inicializar componentes
        initViews()
        
        // Configurar listeners
        setupListeners()
        
        // Focus automático al EditText
        editTextName.requestFocus()
    }
    
    private fun initViews() {
        textViewWelcome = findViewById(R.id.textViewWelcome)
        editTextName = findViewById(R.id.editTextName)
        textInputLayout = findViewById(R.id.textInputLayout)
        buttonGreet = findViewById(R.id.buttonGreet)
        buttonReset = findViewById(R.id.buttonReset)
    }
    
    private fun setupListeners() {
        // Configurar el evento click del botón Saludar
        buttonGreet.setOnClickListener {
            val name = editTextName.text.toString().trim()
            
            // Validar que el campo no esté vacío
            if (name.isEmpty()) {
                textInputLayout.error = getString(R.string.empty_name_error)
                shakeView(textInputLayout)
                return@setOnClickListener
            }
            
            // Validación avanzada: solo letras y espacios
            if (!name.matches(Regex("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$"))) {
                textInputLayout.error = getString(R.string.invalid_name_error)
                shakeView(textInputLayout)
                return@setOnClickListener
            }
            
            // Limpiar error si existía
            textInputLayout.error = null
            
            // Ocultar el teclado
            hideKeyboard()
            
            // Actualizar el TextView con animación
            val personalizedMessage = getString(R.string.personalized_greeting, name)
            updateWelcomeMessage(personalizedMessage)
            
            // Mostrar Toast de éxito
            Toast.makeText(this, "¡Saludos enviados! 👋", Toast.LENGTH_SHORT).show()
        }
        
        // Configurar el botón Reset
        buttonReset.setOnClickListener {
            resetForm()
        }
        
        // Limpiar error al escribir
        editTextName.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) {
                textInputLayout.error = null
            }
        }
    }
    
    private fun updateWelcomeMessage(message: String) {
        // Animación de fade out
        val fadeOut = ObjectAnimator.ofFloat(textViewWelcome, "alpha", 1f, 0f)
        fadeOut.duration = 300
        
        fadeOut.addUpdateListener {
            if (it.animatedValue == 0f) {
                textViewWelcome.text = message
            }
        }
        
        // Animación de fade in
        val fadeIn = ObjectAnimator.ofFloat(textViewWelcome, "alpha", 0f, 1f)
        fadeIn.duration = 300
        
        // Animación de escala
        val scaleX = ObjectAnimator.ofFloat(textViewWelcome, "scaleX", 0.8f, 1f)
        val scaleY = ObjectAnimator.ofFloat(textViewWelcome, "scaleY", 0.8f, 1f)
        scaleX.duration = 300
        scaleY.duration = 300
        
        // Ejecutar animaciones secuencialmente
        val animatorSet = AnimatorSet()
        animatorSet.play(fadeOut).before(fadeIn)
        animatorSet.play(fadeIn).with(scaleX).with(scaleY)
        animatorSet.start()
    }
    
    private fun resetForm() {
        // Limpiar el campo de texto
        editTextName.text?.clear()
        
        // Restaurar mensaje de bienvenida original
        updateWelcomeMessage(getString(R.string.welcome_message))
        
        // Limpiar error
        textInputLayout.error = null
        
        // Dar focus al campo
        editTextName.requestFocus()
        
        // Mostrar teclado
        showKeyboard()
        
        Toast.makeText(this, "Formulario reiniciado", Toast.LENGTH_SHORT).show()
    }
    
    private fun hideKeyboard() {
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(editTextName.windowToken, 0)
    }
    
    private fun showKeyboard() {
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.showSoftInput(editTextName, InputMethodManager.SHOW_IMPLICIT)
    }
    
    private fun shakeView(view: View) {
        val shake = ObjectAnimator.ofFloat(view, "translationX", 0f, 25f, -25f, 25f, -25f, 15f, -15f, 6f, -6f, 0f)
        shake.duration = 500
        shake.start()
    }
}