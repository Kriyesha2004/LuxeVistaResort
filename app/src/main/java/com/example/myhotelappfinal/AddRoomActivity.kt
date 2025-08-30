package com.example.myhotelappfinal

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myhotelappfinal.data.DatabaseBuilder
import com.example.myhotelappfinal.data.entities.RoomEntity
import kotlinx.coroutines.launch

class AddRoomActivity : AppCompatActivity() {

    private lateinit var etRoomNumber: EditText
    private lateinit var etRoomType: EditText
    private lateinit var etPrice: EditText
    private lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_room)

        etRoomType = findViewById(R.id.etRoomType)
        etPrice = findViewById(R.id.etPrice)
        btnSave = findViewById(R.id.btnSaveRoom)

        btnSave.setOnClickListener {
            val roomType = etRoomType.text.toString().trim()
            val price = etPrice.text.toString().toDoubleOrNull()

            if (roomType.isNotEmpty() && price != null) {
                lifecycleScope.launch {
                    val db = DatabaseBuilder.getInstance(this@AddRoomActivity)
                    val room = RoomEntity(
                        roomId = 0,      // autoGenerate
                        type = roomType,
                        price = price,
                        available = true  // set available by default
                    )
                    db.roomDao().insert(room)
                    runOnUiThread {
                        Toast.makeText(this@AddRoomActivity, "Room added!", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                }
            } else {
                Toast.makeText(this, "Please fill all fields correctly", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
