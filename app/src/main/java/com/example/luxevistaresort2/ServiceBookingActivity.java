package com.example.luxevistaresort2;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ServiceBookingActivity extends AppCompatActivity {

    TextView textServiceName, textServicePrice;
    EditText editDate, editTime;
    Button btnConfirm;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_booking);

        textServiceName = findViewById(R.id.textServiceName);
        textServicePrice = findViewById(R.id.textServicePrice);
        editDate = findViewById(R.id.editDate);
        editTime = findViewById(R.id.editTime);
        btnConfirm = findViewById(R.id.btnConfirm);

        Intent intent = getIntent();
        String name = intent.getStringExtra("serviceName");
        double price = intent.getDoubleExtra("servicePrice", 0);

        textServiceName.setText(name);
        textServicePrice.setText("LKR " + price);

        btnConfirm.setOnClickListener(v -> {
            if (editDate.getText().toString().isEmpty() || editTime.getText().toString().isEmpty()) {
                Toast.makeText(this, "Please enter date and time", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Service reserved successfully!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
