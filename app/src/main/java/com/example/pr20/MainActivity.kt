package com.example.pr20

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class MainActivity : AppCompatActivity() {

    private lateinit var edName: EditText
    private lateinit var edSName: EditText
    private lateinit var edPatronymic: EditText
    private lateinit var edMail: EditText
    private lateinit var edPhone: EditText
    private lateinit var edAge: EditText
    private lateinit var btnSave: Button
    private lateinit var btnRead: Button
    private lateinit var txtDisplay: TextView
    private lateinit var myDataBase: DatabaseReference
    private val USER_KEY = "User"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        edName = findViewById(R.id.edName)
        edSName = findViewById(R.id.edSName)
        edPatronymic = findViewById(R.id.edPatronymic)
        edMail = findViewById(R.id.edMail)
        edPhone = findViewById(R.id.edPhone)
        edAge = findViewById(R.id.edAge)
        btnSave = findViewById(R.id.btnSave)
        btnRead = findViewById(R.id.btnRead)
        txtDisplay = findViewById(R.id.txtDisplay)
        myDataBase = FirebaseDatabase.getInstance().getReference(USER_KEY)
        btnSave.setOnClickListener {
            saveData()
        }
        btnRead.setOnClickListener {
            readData()
        }
    }

    private fun saveData() {
        val name = edName.text.toString().trim()
        val surname = edSName.text.toString().trim()
        val patronymic = edPatronymic.text.toString().trim()
        val email = edMail.text.toString().trim()
        val phone = edPhone.text.toString().toLongOrNull() ?: 0L
        val age = edAge.text.toString().toIntOrNull() ?: 0
        if (name.isEmpty() || surname.isEmpty()) {
            Toast.makeText(this, "Заполните Имя и Фамилию!", Toast.LENGTH_SHORT).show()
            return
        }
        val newUser = User(
            Age = age,
            Email = email,
            Name = name,
            Patronymic = patronymic,
            Phone = phone,
            Surname = surname
        )
        val id = myDataBase.push().key
        if (id != null) {
            myDataBase.child(id).setValue(newUser)
                .addOnSuccessListener {
                    Toast.makeText(this, "Данные успешно сохранены!", Toast.LENGTH_SHORT).show()
                    clearFields()
                }
                .addOnFailureListener { e ->
                    Toast.makeText(this, "Ошибка сохранения: ${e.message}", Toast.LENGTH_SHORT).show()
                }
        }
    }
    private fun readData() {
        myDataBase.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val sb = StringBuilder()
                for (ds in snapshot.children) {
                    val user = ds.getValue(User::class.java)
                    if (user != null) {
                        sb.append("ФИО: ${user.Surname} ${user.Name} ${user.Patronymic}\n")
                        sb.append("Email: ${user.Email} | Тел: ${user.Phone}\n")
                        sb.append("Возраст: ${user.Age}\n")
                        sb.append("-----------------------------\n")
                    }
                }
                txtDisplay.text = sb.toString()
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@MainActivity, "Ошибка чтения: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
    private fun clearFields() {
        edName.text.clear()
        edSName.text.clear()
        edPatronymic.text.clear()
        edMail.text.clear()
        edPhone.text.clear()
        edAge.text.clear()
    }
}