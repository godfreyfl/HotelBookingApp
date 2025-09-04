package com.example.hotelbookingapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;

public class UserProfileActivity extends AppCompatActivity {
    private SharedPreferences sharedPreferences;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_profile);

        mAuth = FirebaseAuth.getInstance();
        sharedPreferences = getSharedPreferences("BOOKINGS", MODE_PRIVATE);

        // Настройка Toolbar
        setSupportActionBar(findViewById(R.id.toolbar));
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Обработка нажатия на "О программе"
        CardView aboutAppItem = findViewById(R.id.aboutAppItem);
        aboutAppItem.setOnClickListener(v -> {
            Intent intent = new Intent(this, AboutAppActivity.class);
            startActivity(intent);
        });

        // Обработка нажатия на "Об авторе"
        CardView aboutAuthorItem = findViewById(R.id.aboutAuthorItem);
        aboutAuthorItem.setOnClickListener(v -> {
            Intent intent = new Intent(this, AboutAuthorActivity.class);
            startActivity(intent);
        });

        // Обработка нажатия на "Бронирования"
        CardView bookingsItem = findViewById(R.id.bookingsItem);
        bookingsItem.setOnClickListener(v -> {
            Intent intent = new Intent(this, UserBookingsActivity.class);
            startActivity(intent);
        });

        CardView logoutItem = findViewById(R.id.logoutItem);
        logoutItem.setOnClickListener(v -> {
            signOut();
        });
    }

    private void signOut() {
        mAuth.signOut();
        // Очищаем SharedPreferences
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        // Исправленный Toast (убрано context: и text)
        Toast.makeText(this, "Вы вышли из аккаунта", Toast.LENGTH_SHORT).show();

        // Исправленный Intent (убрано packageContext:)
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}