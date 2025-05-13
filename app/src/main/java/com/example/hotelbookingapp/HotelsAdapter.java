package com.example.hotelbookingapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

public class HotelsAdapter extends RecyclerView.Adapter<HotelsAdapter.HotelViewHolder> {
    private final List<Hotel> hotels;
    private final OnHotelClickListener listener;

    public interface OnHotelClickListener {
        void onHotelClick(Hotel hotel);
    }

    public HotelsAdapter(List<Hotel> hotels, OnHotelClickListener listener) {
        this.hotels = hotels;
        this.listener = listener;
    }

    @NonNull
    @Override
    public HotelViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_hotel, parent, false);
        return new HotelViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HotelViewHolder holder, int position) {
        Hotel hotel = hotels.get(position);

        holder.hotelName.setText(hotel.getName());
        holder.hotelLocation.setText(hotel.getLocation());

        // Получаем минимальную цену среди всех номеров
        int minPrice = Integer.MAX_VALUE;
        StringBuilder roomTypes = new StringBuilder();
        for (Room room : hotel.getRooms()) {
            if (room.getPricePerNight() < minPrice) {
                minPrice = room.getPricePerNight();
            }
            if (roomTypes.length() > 0) roomTypes.append(", ");
            roomTypes.append(room.getType());
        }

        holder.hotelMinPrice.setText("от " + minPrice + " ₽");
        holder.hotelRoomTypes.setText("Номера: " + roomTypes.toString());

        Glide.with(holder.itemView.getContext())
                .load(hotel.getImageUrl())
                .placeholder(R.drawable.placeholder_hotel)
                .into(holder.hotelImage);

        holder.itemView.setOnClickListener(v -> listener.onHotelClick(hotel));
    }

    @Override
    public int getItemCount() {
        return hotels.size();
    }

    static class HotelViewHolder extends RecyclerView.ViewHolder {
        final ImageView hotelImage;
        final TextView hotelName;
        final TextView hotelLocation;
        final TextView hotelRoomTypes;
        final TextView hotelMinPrice;

        public HotelViewHolder(@NonNull View itemView) {
            super(itemView);
            hotelImage = itemView.findViewById(R.id.hotelImage);
            hotelName = itemView.findViewById(R.id.hotelName);
            hotelLocation = itemView.findViewById(R.id.hotelLocation);
            hotelRoomTypes = itemView.findViewById(R.id.hotelRoomTypes);
            hotelMinPrice = itemView.findViewById(R.id.hotelMinPrice);
        }
    }
}
