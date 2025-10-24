package com.example.mobileappproject




import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class LoginActivity : AppCompatActivity() {

    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sharedPreferences = getSharedPreferences("login_prefs", Context.MODE_PRIVATE)

        // Validar si ya hay un usuario guardado
        if (isUserLoggedIn()) {
            goToMainActivity()
            return
        }

        setContentView(R.layout.activity_login)

        val userInput = findViewById<EditText>(R.id.editTextUser)
        val passwordInput = findViewById<EditText>(R.id.editTextPassword)
        val loginButton = findViewById<Button>(R.id.buttonLogin)

        loginButton.setOnClickListener {
            val user = userInput.text.toString()
            val password = passwordInput.text.toString()


            if (user.isNotEmpty() && password.isNotEmpty()) {

                saveUser(user)
                goToMainActivity()
            } else {
                Toast.makeText(this, "Por favor, llena ambos campos", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun isUserLoggedIn(): Boolean {

        return sharedPreferences.getString("USER", null)?.isNotEmpty() ?: false
    }

    private fun saveUser(user: String) {
        val editor = sharedPreferences.edit()
        editor.putString("USER", user)
        editor.apply()
    }

    private fun goToMainActivity() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}
