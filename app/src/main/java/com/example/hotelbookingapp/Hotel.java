package com.example.hotelbookingapp;

import android.os.Parcel;
import android.os.Parcelable;

public class Hotel implements Parcelable {
    private final int id;
    private final String name;
    private final String location;
    private final int imageResId;
    private final int price;
    private final float rating;

    public Hotel(int id, String name, String location, int imageResId, int price, float rating) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.imageResId = imageResId;
        this.price = price;
        this.rating = rating;
    }

    protected Hotel(Parcel in) {
        id = in.readInt();
        name = in.readString();
        location = in.readString();
        imageResId = in.readInt();
        price = in.readInt();
        rating = in.readFloat();
    }

    public static final Creator<Hotel> CREATOR = new Creator<Hotel>() {
        @Override
        public Hotel createFromParcel(Parcel in) {
            return new Hotel(in);
        }

        @Override
        public Hotel[] newArray(int size) {
            return new Hotel[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(name);
        dest.writeString(location);
        dest.writeInt(imageResId);
        dest.writeInt(price);
        dest.writeFloat(rating);
    }

    // Геттеры
    public int getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public int getImageResId() { return imageResId; }
    public int getPrice() { return price; }
    public float getRating() { return rating; }
}