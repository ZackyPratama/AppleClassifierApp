package com.example.p2
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.p2.basic_api.data.firebase.FirebaseAuthService
import com.example.p2.basic_api.data.repository.FirebaseRepository
import com.example.p2.basic_api.ui.viewModel.FirebaseViewModel
import com.example.p2.basic_api.utils.Resource
import com.example.p2.basic_api.utils.ViewModelFactory
import com.example.p2.main.MainActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    // Firebase Login P13
    private val firebaseViewModel: FirebaseViewModel by viewModels {
        ViewModelFactory(FirebaseViewModel::class.java) {
            val repository = FirebaseRepository(FirebaseAuthService())
            FirebaseViewModel(repository)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val sharpref: SharedPreferences = getSharedPreferences("userpref", Context.MODE_PRIVATE)
        val username_p = sharpref.getString("username", null)
        val password_p = sharpref.getString("password", null)
        val username: EditText = findViewById(R.id.username)
        val password: EditText = findViewById(R.id.password)
        val btnlogin: Button = findViewById(R.id.btnlogin)
        val btnregis: Button = findViewById(R.id.btnregis)

        //cek flag is login

        val islogin = FirebaseAuth.getInstance().currentUser != null
        if (islogin) {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
        btnlogin.setOnClickListener {
            val a = username.text.toString()
            val b = password.text.toString()
//            val c = username_p
//            val d = password_p
//
//            if (a == c && b == d) {
//                val editor = sharpref.edit()
//                editor.putString("isLogin","1")
//                editor.apply()
//
//                //pemanggilan intent untuk pindah activity
//                val intent = Intent(this, MainActivity::class.java)
//                startActivity(intent)
//                finish()
//            } else {
//                Toast.makeText(this, "Username atau password salah", Toast.LENGTH_SHORT).show()
//            }

            //Firebase Login P13
            if (a.isEmpty() || b.isEmpty()) {
                Toast.makeText(this, "Username dan Password tidak boleh kosong", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            firebaseViewModel.login(this, a, b)
        }

        firebaseViewModel.loginState.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    Log.d("Firebase User Authentication", "Mengirim Username Password...")
                }

                is Resource.Success -> {
                    Log.d(
                        "Firebase User Authetication",
                        "Halo ${firebaseViewModel.getCurrentUser().toString()}"
                    )
                    val user = resource.data
                    val editor = sharpref.edit()

                    //Tidak perlu lagi, karena sudah dihandle oleh FirebaseAuth.getInstance().currentUser
                    //editor.putString("isLogin", "1")

                    editor.putString("username", user?.username)
                    editor.apply()

                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                }

                is Resource.Error -> {
                    Toast.makeText(this, resource.message, Toast.LENGTH_SHORT).show()
                }

                else -> {}
            }
        }

        btnregis.setOnClickListener{
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}





