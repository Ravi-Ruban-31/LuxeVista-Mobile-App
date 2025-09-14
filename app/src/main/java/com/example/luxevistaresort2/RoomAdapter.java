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

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {

    private Context context;
    private List<Room> roomList;

    public RoomAdapter(Context context, List<Room> roomList) {
        this.context = context;
        this.roomList = roomList;
    }

    @NonNull
    @Override
    public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.room_item, parent, false);
        return new RoomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
        Room room = roomList.get(position);

        holder.textRoomName.setText(room.getName());
        holder.textRoomDescription.setText(room.getDescription());
        holder.textRoomPrice.setText("LKR " + room.getPrice());

        holder.imageRoom.setImageResource(room.getImageResId());

        holder.btnBook.setOnClickListener(v -> {
            Intent intent = new Intent(context, RoomBookingActivity.class);
            intent.putExtra("roomType", room.getName());
            intent.putExtra("roomPrice", room.getPrice());
            context.startActivity(intent);
        });
    }


    @Override
    public int getItemCount() {
        return roomList.size();
    }

    public static class RoomViewHolder extends RecyclerView.ViewHolder {
        TextView textRoomName, textRoomDescription, textRoomPrice;
        ImageView imageRoom;
        Button btnBook;

        public RoomViewHolder(@NonNull View itemView) {
            super(itemView);
            textRoomName = itemView.findViewById(R.id.textRoomName);
            textRoomDescription = itemView.findViewById(R.id.textRoomDescription);
            textRoomPrice = itemView.findViewById(R.id.textRoomPrice);
            imageRoom = itemView.findViewById(R.id.imageRoom);
            btnBook = itemView.findViewById(R.id.btnBook);
        }
    }
}
