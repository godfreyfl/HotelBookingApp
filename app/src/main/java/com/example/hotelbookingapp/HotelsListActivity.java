package com.example.hotelbookingapp;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HotelsListActivity extends AppCompatActivity implements HotelsAdapter.OnHotelClickListener {
    private RecyclerView recyclerView;
    private ImageView userProfileIcon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hotels_list);

        recyclerView = findViewById(R.id.hotelsRecyclerView);
        userProfileIcon = findViewById(R.id.userProfileIcon);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Обработчик клика по иконке пользователя
        userProfileIcon.setOnClickListener(v -> {
            Intent intent = new Intent(this, UserProfileActivity.class);
            startActivity(intent);
        });

        loadHotels();
    }

    private void loadHotels() {
        List<Hotel> hotels = new ArrayList<>();

        hotels.add(new Hotel(1, "Grand Hotel", "Москва", R.drawable.hotel1, 5000, 4.5f));
        hotels.add(new Hotel(2, "Beach Resort", "Сочи", R.drawable.hotel2, 6000, 4.2f));
        hotels.add(new Hotel(3, "River View", "Санкт-Петербург", R.drawable.hotel3, 4500, 4.3f));
        hotels.add(new Hotel(4, "Golden Palace", "Казань", R.drawable.hotel4, 4800, 4.6f));
        hotels.add(new Hotel(5, "Northern Lights", "Мурманск", R.drawable.hotel5, 3000, 4.1f));
        hotels.add(new Hotel(6, "Imperial Resort", "Сочи", R.drawable.hotel6, 12000, 4.9f));

        HotelsAdapter adapter = new HotelsAdapter(hotels, this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onHotelClick(Hotel hotel) {
        Intent intent = new Intent(this, HotelBookingActivity.class);
        intent.putExtra("hotel", hotel);
        startActivity(intent);
    }
}