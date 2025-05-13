package com.example.hotelbookingapp;

import java.time.LocalDate;

public class BookingPeriod {
    private final LocalDate startDate;
    private final LocalDate endDate;

    public BookingPeriod(LocalDate startDate, LocalDate endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }
}
