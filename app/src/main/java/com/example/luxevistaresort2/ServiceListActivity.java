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

public class ServiceListActivity extends AppCompatActivity {

    RecyclerView recyclerServices;
    List<Service> serviceList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_list);

        recyclerServices = findViewById(R.id.recyclerServices);
        recyclerServices.setLayoutManager(new LinearLayoutManager(this));

        serviceList = new ArrayList<>();
        serviceList.add(new Service("Spa Treatment", "Relaxing full-body massage", 10000, R.drawable.spa));
        serviceList.add(new Service("Fine Dining", "5-course luxury meal", 15000, R.drawable.dining));
        serviceList.add(new Service("Poolside Cabana", "Private cabana by the pool", 7000, R.drawable.cabana));
        serviceList.add(new Service("Beach Tour", "Sunset boat cruise", 12000, R.drawable.beach_tour));



        ServiceAdapter adapter = new ServiceAdapter(this, serviceList);
        recyclerServices.setAdapter(adapter);
    }
}
