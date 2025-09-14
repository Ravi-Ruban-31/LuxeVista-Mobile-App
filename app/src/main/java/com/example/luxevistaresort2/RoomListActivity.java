package com.example.luxevistaresort2;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class RoomListActivity extends AppCompatActivity {

    RecyclerView recyclerRooms;
    RoomAdapter adapter;
    List<Room> roomList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room_list);

        recyclerRooms = findViewById(R.id.recyclerRooms);
        recyclerRooms.setLayoutManager(new LinearLayoutManager(this));

        roomList = new ArrayList<>();
        roomList.add(new Room("Ocean View Suite", "Spacious suite with sea view", 25000, R.drawable.room1));
        roomList.add(new Room("Deluxe Garden Room", "Overlooking tropical gardens", 18000, R.drawable.room2));
        roomList.add(new Room("Beachfront Villa", "Private villa on the beach", 32000, R.drawable.room3));



        adapter = new RoomAdapter(this, roomList);
        recyclerRooms.setAdapter(adapter);
    }
}
