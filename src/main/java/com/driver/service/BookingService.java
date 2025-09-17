package com.driver.service;

import com.driver.model.Booking;
import com.driver.model.Hotel;
import com.driver.repository.BookingRepository;
import com.driver.repository.HotelRepository;

import java.util.*;

public class BookingService {

    private final BookingRepository bookingRepository;
    private final HotelRepository hotelRepository;

    public BookingService() {
        this.bookingRepository = new BookingRepository();
        this.hotelRepository = new HotelRepository();
    }

    // constructor for injection / testing
    public BookingService(BookingRepository bookingRepository, HotelRepository hotelRepository) {
        this.bookingRepository = bookingRepository;
        this.hotelRepository = hotelRepository;
    }

    public int bookRoom(Booking booking) {
        if (booking == null) return -1;

        String hotelName = booking.getHotelName();
        Hotel hotel = hotelRepository.findHotelByName(hotelName);
        if (hotel == null) return -1;

        int available = hotel.getAvailableRooms();
        int roomsToBook = booking.getNoOfRooms();

        if (available < roomsToBook) {
            return -1;
        }

        // generate bookingId
        String bookingId = UUID.randomUUID().toString();
        booking.setBookingId(bookingId);

        int amount = roomsToBook * hotel.getPricePerNight();
        booking.setAmountToBePaid(amount);

        // reduce available rooms and save hotel
        hotel.setAvailableRooms(available - roomsToBook);
        hotelRepository.updateHotel(hotel);

        // save booking
        bookingRepository.saveBooking(booking);

        return amount;
    }

    public int countBookingsByAadhar(int aadhar) {
        return bookingRepository.findBookingsByAadhar(aadhar).size();
    }
}
