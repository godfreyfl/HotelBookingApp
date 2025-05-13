package com.example.hotelbookingapp;

import android.os.Build;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HotelsListActivity extends AppCompatActivity implements HotelsAdapter.OnHotelClickListener {
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hotels_list);

        recyclerView = findViewById(R.id.hotelsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadHotels();
    }

    private void loadHotels() {
        // Создаем тестовые данные
        List<Hotel> hotels = new ArrayList<>();

        // Отель 1
        List<Room> rooms1 = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            rooms1 = Arrays.asList(
                    new Room(1, "Двуспальный", 1, 2, 5000,
                            Arrays.asList("Wi-Fi", "Кондиционер"),
                            Arrays.asList(
                                    new BookingPeriod(LocalDate.of(2023, 6, 10), LocalDate.of(2023, 6, 15)),
                                    new BookingPeriod(LocalDate.of(2023, 6, 20), LocalDate.of(2023, 6, 25))
                            )),
                    new Room(2, "Люкс", 1, 2, 8000,
                            Arrays.asList("Wi-Fi", "Кондиционер", "Завтрак"),
                            Arrays.asList(
                                    new BookingPeriod(LocalDate.of(2023, 6, 5), LocalDate.of(2023, 6, 12))
                            ))
            );
        }
        hotels.add(new Hotel(1, "Grand Hotel", "Москва", "https://example.com/hotel1.jpg", rooms1, 4.5f));

        // Отель 2
        List<Room> rooms2 = Arrays.asList(
                new Room(3, "Трёхспальный", 2, 3, 6000,
                        Arrays.asList("Wi-Fi", "Телевизор"),
                        new ArrayList<>())
        );
        hotels.add(new Hotel(2, "Beach Resort", "Сочи", "https://example.com/hotel2.jpg", rooms2, 4.2f));

        // Устанавливаем адаптер
        HotelsAdapter adapter = new HotelsAdapter(hotels, this);
        recyclerView.setAdapter(adapter);

        // Отель 3 (новый)
        List<Room> rooms3 = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            rooms3 = Arrays.asList(
                    new Room(4, "Стандарт", 1, 2, 4500,
                            Arrays.asList("Wi-Fi", "Телевизор"),
                            Arrays.asList(
                                    new BookingPeriod(LocalDate.of(2023, 6, 8), LocalDate.of(2023, 6, 12))
                            )),
                    new Room(5, "Семейный", 2, 4, 7500,
                            Arrays.asList("Wi-Fi", "Телевизор", "Мини-кухня"),
                            new ArrayList<>())
            );
        }
        hotels.add(new Hotel(3, "River View", "Санкт-Петербург", "https://example.com/hotel3.jpg", rooms3, 4.3f));

        // Отель 4 (новый)
        List<Room> rooms5 = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            rooms5 = Arrays.asList(
                    new Room(9, "Стандарт", 1, 2, 4800,
                            Arrays.asList("Wi-Fi", "Телевизор", "Фен"),
                            new ArrayList<>()),
                    new Room(10, "Люкс", 1, 2, 8500,
                            Arrays.asList("Wi-Fi", "Кондиционер", "Гидромассажная ванна"),
                            Arrays.asList(
                                    new BookingPeriod(LocalDate.of(2023, 6, 25), LocalDate.of(2023, 6, 30))
                            )
                    ));
        }
        hotels.add(new Hotel(5, "Golden Palace", "Казань", "https://example.com/hotel5.jpg", rooms5, 4.6f));

        // Отель 5 (новый)
        List<Room> rooms6 = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            rooms6 = Arrays.asList(
                    new Room(11, "Эконом", 1, 1, 3000,
                            Arrays.asList("Wi-Fi"),
                            Arrays.asList(
                                    new BookingPeriod(LocalDate.of(2023, 6, 5), LocalDate.of(2023, 6, 10))
                            )),
                    new Room(12, "Стандарт", 1, 2, 5000,
                            Arrays.asList("Wi-Fi", "Телевизор"),
                            new ArrayList<>())
            );
        }
        hotels.add(new Hotel(6, "Northern Lights", "Мурманск", "https://example.com/hotel6.jpg", rooms6, 4.1f));

        // Отель 6 (новый)
        List<Room> rooms7 = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            rooms7 = Arrays.asList(
                    new Room(13, "Вип-люкс", 1, 2, 12000,
                            Arrays.asList("Wi-Fi", "Кондиционер", "Джакузи", "Бар"),
                            new ArrayList<>()),
                    new Room(14, "Президентский", 2, 4, 20000,
                            Arrays.asList("Wi-Fi", "Кондиционер", "Личный бассейн", "Бутик"),
                            Arrays.asList(
                                    new BookingPeriod(LocalDate.of(2023, 6, 15), LocalDate.of(2023, 6, 20))
                            ))
            );
        }
        hotels.add(new Hotel(7, "Imperial Resort", "Сочи", "https://example.com/hotel7.jpg", rooms7, 4.9f));
    }

    @Override
    public void onHotelClick(Hotel hotel) {
        // Обработка клика по отелю
        // Можно открыть детальную информацию с возможностью бронирования
        // HotelDetailsActivity.start(this, hotel);
    }
}