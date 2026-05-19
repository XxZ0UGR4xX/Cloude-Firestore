package com.example.cloudefirestore

import android.graphics.Color
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        auth = FirebaseAuth.getInstance()
        db   = FirebaseFirestore.getInstance()

        // Se ha quitado la animación del ImageView ya que ahora la imagen es el fondo completo

        val hintColor  = Color.parseColor("#C084FC") // Color más claro para que se vea mejor sobre el fondo oscuro
        val etEmail    = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        etEmail.setHintTextColor(hintColor)
        etPassword.setHintTextColor(hintColor)

        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val tvRegister  = findViewById<TextView>(R.id.tvRegister)

        btnRegister.setOnClickListener {
            val email    = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "¡Completa todos los campos, entrenador!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val uid = auth.currentUser!!.uid
                        val usuario = hashMapOf("correo" to email, "uid" to uid)
                        db.collection("usuarios").document(uid).set(usuario)
                        Toast.makeText(this, "👻 ¡Usuario registrado con éxito!", Toast.LENGTH_LONG).show()
                    } else {
                        Toast.makeText(this, task.exception?.message ?: "Error desconocido", Toast.LENGTH_LONG).show()
                    }
                }
        }

        tvRegister.setOnClickListener {
            Toast.makeText(this, "Pantalla de registro próximamente 👻", Toast.LENGTH_SHORT).show()
        }
    }
}