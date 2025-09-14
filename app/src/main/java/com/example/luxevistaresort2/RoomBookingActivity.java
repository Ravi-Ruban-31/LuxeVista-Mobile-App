package com.example.luxevistaresort2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RoomBookingActivity extends AppCompatActivity {

    TextView textRoomType, textRoomPrice;
    EditText editCheckIn, editCheckOut;
    Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room_booking);

        textRoomType = findViewById(R.id.textRoomType);
        textRoomPrice = findViewById(R.id.textRoomPrice);
        editCheckIn = findViewById(R.id.editCheckIn);
        editCheckOut = findViewById(R.id.editCheckOut);
        btnConfirm = findViewById(R.id.btnConfirm);

        Intent intent = getIntent();
        String type = intent.getStringExtra("roomType");
        double price = intent.getDoubleExtra("roomPrice", 0);

        textRoomType.setText(type);
        textRoomPrice.setText("LKR " + price);

        btnConfirm.setOnClickListener(v -> {
            String checkIn = editCheckIn.getText().toString();
            String checkOut = editCheckOut.getText().toString();

            if (checkIn.isEmpty() || checkOut.isEmpty()) {
                Toast.makeText(this, "Enter all fields", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Room booked successfully!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
