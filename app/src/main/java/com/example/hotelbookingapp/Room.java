package com.example.hotelbookingapp;

import android.os.Build;

import java.time.LocalDate;
import java.util.List;

public class Room {
    private final int id;
    private final String type;
    private final int beds;
    private final int maxOccupancy;
    private final int pricePerNight;
    private final List<String> amenities;
    private final List<BookingPeriod> bookings;

    public Room(int id, String type, int beds, int maxOccupancy,
                int pricePerNight, List<String> amenities,
                List<BookingPeriod> bookings) {
        this.id = id;
        this.type = type;
        this.beds = beds;
        this.maxOccupancy = maxOccupancy;
        this.pricePerNight = pricePerNight;
        this.amenities = amenities;
        this.bookings = bookings;
    }

    public boolean isAvailable(LocalDate checkIn, LocalDate checkOut) {
        for (BookingPeriod booking : bookings) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                if (!(checkOut.isBefore(booking.getStartDate()) &&
                        !checkIn.isAfter(booking.getEndDate()))) {
                    return false;
                }
            }
        }
        return true;
    }

    // Getters
    public int getId() { return id; }
    public String getType() { return type; }
    public int getBeds() { return beds; }
    public int getMaxOccupancy() { return maxOccupancy; }
    public int getPricePerNight() { return pricePerNight; }
    public List<String> getAmenities() { return amenities; }
}
