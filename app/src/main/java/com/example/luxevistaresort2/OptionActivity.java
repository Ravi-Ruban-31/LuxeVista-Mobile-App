package com.example.luxevistaresort2;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class OptionActivity extends AppCompatActivity {

    TextView welcomeText;

    private Button obtnbook;
    private Button obtnservice;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_option);


        welcomeText = findViewById(R.id.welcomeText);


        SharedPreferences prefs = getSharedPreferences("LuxeVistaPrefs", MODE_PRIVATE);
        String name = prefs.getString("name", "Guest");

        welcomeText.setText("Welcome to LuxeVista, " + name + "!");

        obtnbook=findViewById(R.id.optbtnbook);
        obtnservice=findViewById(R.id.optbtnservice);

        Button obtnbook = findViewById(R.id.optbtnbook);
        obtnbook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(OptionActivity.this, RoomListActivity.class);
                startActivity(intent);
            }
        });

        Button obtnservice = findViewById(R.id.optbtnservice);
        obtnservice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(OptionActivity.this, ServiceListActivity.class);
                startActivity(intent);
            }
        });



    }
}