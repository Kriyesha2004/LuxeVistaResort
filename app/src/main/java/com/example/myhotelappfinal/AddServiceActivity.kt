package com.example.myhotelappfinal

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myhotelappfinal.data.DatabaseBuilder
import com.example.myhotelappfinal.data.entities.ServiceEntity
import kotlinx.coroutines.launch

class AddServiceActivity : AppCompatActivity() {

    private lateinit var etServiceName: EditText
    private lateinit var etServicePrice: EditText
    private lateinit var btnSaveService: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_service)

        etServiceName = findViewById(R.id.etServiceName)
        etServicePrice = findViewById(R.id.etServicePrice)
        btnSaveService = findViewById(R.id.btnSaveService)

        btnSaveService.setOnClickListener {
            val name = etServiceName.text.toString().trim()
            val price = etServicePrice.text.toString().toDoubleOrNull()

            if (name.isNotEmpty() && price != null) {
                lifecycleScope.launch {
                    val db = DatabaseBuilder.getInstance(this@AddServiceActivity)
                    val service = ServiceEntity(
                        serviceId = 0, // auto-generate
                        name = name,
                        price = price
                    )
                    db.serviceDao().insert(service)
                    runOnUiThread {
                        Toast.makeText(this@AddServiceActivity, "Service added!", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                }
            } else {
                Toast.makeText(this, "Please fill all fields correctly", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
