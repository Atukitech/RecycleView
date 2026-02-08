package com.example.pvoting

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.pvoting.databinding.ActivityLoginBinding


class login : AppCompatActivity() {
    private  lateinit var binding: ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.BtnF.setOnClickListener {
            Toast.makeText(this, "begin button clicked", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this@login, WelcomePage::class.java))
        }
    }
}