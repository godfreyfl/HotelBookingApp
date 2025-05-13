package com.example.hotelbookingapp;

import java.util.List;

public class Hotel {
    private final int id;
    private final String name;
    private final String location;
    private final String imageUrl;
    private final List<Room> rooms;
    private final float rating;

    public Hotel(int id, String name, String location, String imageUrl,
                 List<Room> rooms, float rating) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.imageUrl = imageUrl;
        this.rooms = rooms;
        this.rating = rating;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getImageUrl() { return imageUrl; }
    public List<Room> getRooms() { return rooms; }
    public float getRating() { return rating; }


}
