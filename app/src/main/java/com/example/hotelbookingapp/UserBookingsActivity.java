package com.example.hotelbookingapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class UserBookingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_bookings);

        // Настройка Toolbar
        setSupportActionBar(findViewById(R.id.toolbar));
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Мои бронирования");
        }

        loadBookings();

    }
    private void loadBookings() {
        SharedPreferences prefs = getSharedPreferences("BOOKINGS", MODE_PRIVATE);
        String bookingData = prefs.getString("LAST_BOOKING", null);

        TextView bookingsText = findViewById(R.id.bookingsText);

        if (bookingData != null) {
            bookingsText.setText(bookingData);
        } else {
            bookingsText.setText("У вас пока нет бронирований");
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}