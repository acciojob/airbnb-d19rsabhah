package com.driver.service;

import com.driver.model.Facility;
import com.driver.model.Hotel;
import com.driver.repository.HotelRepository;

import java.util.*;

public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService() {
        this.hotelRepository = new HotelRepository();
    }

    // constructor for testing / manual wiring
    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public String addHotel(Hotel hotel) {
        return hotelRepository.addHotel(hotel);
    }

    public Hotel getHotelByName(String hotelName) {
        return hotelRepository.findHotelByName(hotelName);
    }

    public String getHotelWithMostFacilities() {
        Collection<Hotel> hotels = hotelRepository.findAllHotels();
        String best = "";
        int maxFacilities = 0;
        boolean foundAtLeastOne = false;

        for (Hotel h : hotels) {
            List<Facility> facs = h.getFacilities();
            int count = (facs == null) ? 0 : facs.size();
            if (count > 0) foundAtLeastOne = true;

            if (count > maxFacilities) {
                maxFacilities = count;
                best = h.getHotelName();
            } else if (count == maxFacilities && count > 0) {
                // tie -> lexicographically smaller
                if (h.getHotelName().compareTo(best) < 0) {
                    best = h.getHotelName();
                }
            }
        }

        if (!foundAtLeastOne) return "";
        return best;
    }

    public Hotel updateFacilities(List<Facility> newFacilities, String hotelName) {
        Hotel hotel = hotelRepository.findHotelByName(hotelName);
        if (hotel == null) return null;

        List<Facility> current = hotel.getFacilities();
        if (current == null) current = new ArrayList<>();

        // add unique ones from newFacilities
        for (Facility f : newFacilities) {
            if (!current.contains(f)) current.add(f);
        }

        hotel.setFacilities(current);
        hotelRepository.updateHotel(hotel);
        return hotel;
    }
}
