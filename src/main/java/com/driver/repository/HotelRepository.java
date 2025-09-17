package com.driver.repository;

import com.driver.model.Facility;
import com.driver.model.Hotel;

import java.util.*;

public class HotelRepository {

    // hotelName -> Hotel
    private final Map<String, Hotel> hotelDb = new HashMap<>();

    public String addHotel(Hotel hotel) {
        if (hotel == null || hotel.getHotelName() == null) return "FAILURE";
        if (hotelDb.containsKey(hotel.getHotelName())) return "FAILURE";
        hotelDb.put(hotel.getHotelName(), hotel);
        return "SUCCESS";
    }

    public Hotel findHotelByName(String hotelName) {
        return hotelDb.get(hotelName);
    }

    public Collection<Hotel> findAllHotels() {
        return hotelDb.values();
    }

    public void updateHotel(Hotel hotel) {
        if (hotel == null || hotel.getHotelName() == null) return;
        hotelDb.put(hotel.getHotelName(), hotel);
    }
}
