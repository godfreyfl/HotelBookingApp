package com.example.hotelbookingapp;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

public class HotelDetailsActivity extends AppCompatActivity {
    public static final String EXTRA_HOTEL = "extra_hotel";

//    public static void start(Context context, Hotel hotel) {
//        Intent intent = new Intent(context, HotelDetailsActivity.class);
//        intent.putExtra(EXTRA_HOTEL, hotel);
//        context.startActivity(intent);
//    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hotel_details);

//        Hotel hotel = getIntent().getParcelableExtra(EXTRA_HOTEL);
//        if (hotel == null) {
//            finish();
//            return;
//        }

        // initViews(hotel);
    }

//    private void initViews(Hotel hotel) {
//        ImageView hotelImage = findViewById(R.id.hotelImage);
//        TextView hotelName = findViewById(R.id.hotelName);
//        TextView hotelLocation = findViewById(R.id.hotelLocation);
//        TextView hotelRating = findViewById(R.id.hotelRating);
//        RecyclerView roomsRecyclerView = findViewById(R.id.roomsRecyclerView);
//        Button bookButton = findViewById(R.id.bookButton);
//
//        // Установка данных отеля
//        hotelImage.setImageResource(hotel.getImageResId());
//        hotelName.setText(hotel.getName());
//        hotelLocation.setText(hotel.getLocation());
//        hotelRating.setText(String.format(Locale.getDefault(), "%.1f ★", hotel.getRating()));
//
//        // Настройка списка номеров
//        RoomsAdapter adapter = new RoomsAdapter(hotel.getRooms());
//        roomsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
//        roomsRecyclerView.setAdapter(adapter);
//
//        bookButton.setOnClickListener(v -> {
//            // Здесь будет логика бронирования
//            showBookingDialog(hotel);
//        });
//    }
//
//    private void showBookingDialog(Hotel hotel) {
//        // Реализация диалога выбора дат
//        new DatePickerDialog(this, (view, year, month, day) -> {
//            LocalDate checkIn = LocalDate.of(year, month + 1, day);
//            // Проверка доступности и бронирование
//            checkAvailability(hotel, checkIn);
//        }, 2023, 5, 20).show();
//    }
//
//    private void checkAvailability(Hotel hotel, LocalDate checkIn) {
//        // Логика проверки доступности
//    }
}