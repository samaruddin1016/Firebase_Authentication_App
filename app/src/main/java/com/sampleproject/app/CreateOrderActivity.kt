package com.sampleproject.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.sampleproject.app.models.OrderData

class CreateOrderActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etAddress: EditText
    private lateinit var etPaymentMode: EditText
    private lateinit var etStatus: EditText
    private lateinit var etOrderId: EditText
    private lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_order)

        etName = findViewById(R.id.etName)
        etAddress = findViewById(R.id.etAddress)
        etPaymentMode = findViewById(R.id.etPaymentMode)
        etStatus = findViewById(R.id.etStatus)
        etOrderId = findViewById(R.id.etOrderId)
        btnSave = findViewById(R.id.btnSave)

        btnSave.setOnClickListener {
            val name = etName.text.toString()
            val address = etAddress.text.toString()
            val paymentMode = etPaymentMode.text.toString()
            val status = etStatus.text.toString()
            val orderId = etOrderId.text.toString()

            if (name.isEmpty() || address.isEmpty() || paymentMode.isEmpty() || status.isEmpty() || orderId.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Create order object
            val newOrder = OrderData(name, address, paymentMode, status, orderId)

            // Send back to MainActivity
            val resultIntent = Intent().apply {
                putExtra("order_name", newOrder.name)
                putExtra("order_address", newOrder.address)
                putExtra("order_payment", newOrder.paymentMode)
                putExtra("order_status", newOrder.paymentStatus)
                putExtra("order_id", newOrder.orderId)
            }
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}