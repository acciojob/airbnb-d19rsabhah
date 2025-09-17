package com.driver.repository;

import com.driver.model.Booking;

import java.util.*;

public class BookingRepository {

    // bookingId -> Booking
    private final Map<String, Booking> bookingDb = new HashMap<>();

    public void saveBooking(Booking booking) {
        if (booking == null || booking.getBookingId() == null) return;
        bookingDb.put(booking.getBookingId(), booking);
    }

    public Collection<Booking> findAllBookings() {
        return bookingDb.values();
    }

    public List<Booking> findBookingsByAadhar(int aadhar) {
        List<Booking> res = new ArrayList<>();
        for (Booking b : bookingDb.values()) {
            if (b.getBookingAadharCard() == aadhar) res.add(b);
        }
        return res;
    }
}
