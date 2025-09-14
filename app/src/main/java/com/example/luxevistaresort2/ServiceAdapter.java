package com.example.luxevistaresort2;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ServiceAdapter extends RecyclerView.Adapter<ServiceAdapter.ServiceViewHolder> {

    private Context context;
    private List<Service> serviceList;

    public ServiceAdapter(Context context, List<Service> serviceList) {
        this.context = context;
        this.serviceList = serviceList;
    }

    @NonNull
    @Override
    public ServiceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.service_item, parent, false);
        return new ServiceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ServiceViewHolder holder, int position) {
        Service service = serviceList.get(position);
        holder.textServiceName.setText(service.getName());
        holder.textServiceDescription.setText(service.getDescription());
        holder.textServicePrice.setText("LKR " + service.getPrice());
        holder.imageService.setImageResource(service.getImageResId());

        holder.btnReserve.setOnClickListener(v -> {
            Intent intent = new Intent(context, ServiceBookingActivity.class);
            intent.putExtra("serviceName", service.getName());
            intent.putExtra("servicePrice", service.getPrice());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return serviceList.size();
    }

    public static class ServiceViewHolder extends RecyclerView.ViewHolder {
        TextView textServiceName, textServiceDescription, textServicePrice;
        ImageView imageService;
        Button btnReserve;

        public ServiceViewHolder(@NonNull View itemView) {
            super(itemView);
            textServiceName = itemView.findViewById(R.id.textServiceName);
            textServiceDescription = itemView.findViewById(R.id.textServiceDescription);
            textServicePrice = itemView.findViewById(R.id.textServicePrice);
            imageService = itemView.findViewById(R.id.imageService);
            btnReserve = itemView.findViewById(R.id.btnReserve);
        }
    }
}
