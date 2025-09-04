package com.example.hotelbookingapp;

import android.app.DatePickerDialog;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.Target;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class HotelBookingActivity extends AppCompatActivity {
    private final Calendar checkInCalendar = Calendar.getInstance();
    private final Calendar checkOutCalendar = Calendar.getInstance();
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hotel_booking);

        // Получаем переданный отель
        Hotel hotel = getIntent().getParcelableExtra("hotel");
        if (hotel == null) {
            finish();
            return;
        }

        // Инициализация UI
        initUI(hotel);
    }

    private void initUI(Hotel hotel) {
        // Заполняем данные об отеле
        Glide.with(this)
                .load(hotel.getImageResId())
                .into((android.widget.ImageView) findViewById(R.id.hotelImage));

        ((TextView) findViewById(R.id.hotelName)).setText(hotel.getName());
        ((TextView) findViewById(R.id.hotelLocation)).setText(hotel.getLocation());
        ((TextView) findViewById(R.id.hotelRating)).setText(String.format(Locale.getDefault(), "%.1f", hotel.getRating()));

        // Настройка выбора дат
        setupDatePickers();

        // Настройка выбора номера
        setupRoomSpinner();

        // Настройка выбора количества гостей
        setupGuestsSelector();
    }

    private void setupDatePickers() {
        TextView etCheckIn = findViewById(R.id.etCheckIn);
        TextView etCheckOut = findViewById(R.id.etCheckOut);

        DatePickerDialog.OnDateSetListener checkInListener = (view, year, month, day) -> {
            checkInCalendar.set(year, month, day);
            etCheckIn.setText(dateFormat.format(checkInCalendar.getTime()));
            validateForm();
        };

        DatePickerDialog.OnDateSetListener checkOutListener = (view, year, month, day) -> {
            checkOutCalendar.set(year, month, day);
            etCheckOut.setText(dateFormat.format(checkOutCalendar.getTime()));
            validateForm();
        };

        etCheckIn.setOnClickListener(v -> new DatePickerDialog(
                this,
                checkInListener,
                checkInCalendar.get(Calendar.YEAR),
                checkInCalendar.get(Calendar.MONTH),
                checkInCalendar.get(Calendar.DAY_OF_MONTH))
                .show());

        etCheckOut.setOnClickListener(v -> new DatePickerDialog(
                this,
                checkOutListener,
                checkOutCalendar.get(Calendar.YEAR),
                checkOutCalendar.get(Calendar.MONTH),
                checkOutCalendar.get(Calendar.DAY_OF_MONTH))
                .show());
    }

    private void setupRoomSpinner() {
        String[] roomTypes = {"Стандарт (5000 ₽/ночь)", "Люкс (8000 ₽/ночь)", "Семейный (6500 ₽/ночь)"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                roomTypes);

        AutoCompleteTextView roomSpinner = findViewById(R.id.roomSpinner);
        roomSpinner.setAdapter(adapter);
        roomSpinner.setOnItemClickListener((parent, view, position, id) -> validateForm());
    }

    private void setupGuestsSelector() {
        TextView tvGuestsCount = findViewById(R.id.tvGuestsCount);
        Button btnIncrease = findViewById(R.id.btnIncrease);
        Button btnDecrease = findViewById(R.id.btnDecrease);

        btnIncrease.setOnClickListener(v -> {
            int count = Integer.parseInt(tvGuestsCount.getText().toString());
            if (count < 10) {
                tvGuestsCount.setText(String.valueOf(count + 1));
            }
        });

        btnDecrease.setOnClickListener(v -> {
            int count = Integer.parseInt(tvGuestsCount.getText().toString());
            if (count > 1) {
                tvGuestsCount.setText(String.valueOf(count - 1));
            }
        });
    }

    //  проверяет, заполнены ли все обязательные поля формы
    private void validateForm() {
        boolean isDatesSelected = !((TextView) findViewById(R.id.etCheckIn)).getText().toString().isEmpty()
                && !((TextView) findViewById(R.id.etCheckOut)).getText().toString().isEmpty();

        boolean isRoomSelected = !((AutoCompleteTextView) findViewById(R.id.roomSpinner)).getText().toString().isEmpty();

        Button btnBook = findViewById(R.id.btnBook);
        btnBook.setEnabled(isDatesSelected && isRoomSelected);

        // Добавляем обработчик клика на кнопку
        if (btnBook.isEnabled()) {
            btnBook.setOnClickListener(v -> showBookingSuccess());
        }
    }

    private void showBookingSuccess() {
        // Получаем выбранные данные
        String hotelName = ((TextView) findViewById(R.id.hotelName)).getText().toString();
        String roomType = ((AutoCompleteTextView) findViewById(R.id.roomSpinner)).getText().toString();
        String checkIn = ((TextView) findViewById(R.id.etCheckIn)).getText().toString();
        String checkOut = ((TextView) findViewById(R.id.etCheckOut)).getText().toString();
        String guests = ((TextView) findViewById(R.id.tvGuestsCount)).getText().toString();

        // Формируем данные бронирования
        String bookingData = String.format(
                "Отель: %s\nТип номера: %s\nДаты: %s - %s\nГостей: %s",
                hotelName, roomType, checkIn, checkOut, guests
        );

        // Сохраняем в SharedPreferences (ДОБАВЛЯЕМ ЭТОТ БЛОК)
        SharedPreferences.Editor editor = getSharedPreferences("BOOKINGS", MODE_PRIVATE).edit();
        editor.putString("LAST_BOOKING", bookingData);
        editor.apply();

        // Показываем уведомление
        Toast.makeText(this, "Бронирование подтверждено!", Toast.LENGTH_LONG).show();

        // Закрываем активити (ДОБАВЛЯЕМ ЭТУ СТРОЧКУ)
        finish();
    }
}