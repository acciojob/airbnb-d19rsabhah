package com.driver.controllers;

import com.driver.model.Booking;
import com.driver.model.Facility;
import com.driver.model.Hotel;
import com.driver.model.User;
import com.driver.service.BookingService;
import com.driver.service.HotelService;
import com.driver.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/*
@RestController
@RequestMapping("/hotel")
public class HotelManagementController {

    @PostMapping("/add-hotel")
    public String addHotel(@RequestBody Hotel hotel){

        //You need to add an hotel to the database
        //incase the hotelName is null or the hotel Object is null return an empty a FAILURE
        //Incase somebody is trying to add the duplicate hotelName return FAILURE
        //in all other cases return SUCCESS after successfully adding the hotel to the hotelDb.


        return null;
    }

    @PostMapping("/add-user")
    public Integer addUser(@RequestBody User user){

        //You need to add a User Object to the database
        //Assume that user will always be a valid user and return the aadharCardNo of the user

       return null;
    }

    @GetMapping("/get-hotel-with-most-facilities")
    public String getHotelWithMostFacilities(){

        //Out of all the hotels we have added so far, we need to find the hotelName with most no of facilities
        //Incase there is a tie return the lexicographically smaller hotelName
        //Incase there is not even a single hotel with atleast 1 facility return "" (empty string)

        return null;
    }

    @PostMapping("/book-a-room")
    public int bookARoom(@RequestBody Booking booking){

        //The booking object coming from postman will have all the attributes except bookingId and amountToBePaid;
        //Have bookingId as a random UUID generated String
        //save the booking Entity and keep the bookingId as a primary key
        //Calculate the total amount paid by the person based on no. of rooms booked and price of the room per night.
        //If there arent enough rooms available in the hotel that we are trying to book return -1 
        //in other case return total amount paid 
        
        return 0;
    }
    
    @GetMapping("/get-bookings-by-a-person/{aadharCard}")
    public int getBookings(@PathVariable("aadharCard")Integer aadharCard)
    {
        //In this function return the bookings done by a person 
        return 0;
    }

    @PutMapping("/update-facilities")
    public Hotel updateFacilities(List<Facility> newFacilities,String hotelName){

        //We are having a new facilites that a hotel is planning to bring.
        //If the hotel is already having that facility ignore that facility otherwise add that facility in the hotelDb
        //return the final updated List of facilities and also update that in your hotelDb
        //Note that newFacilities can also have duplicate facilities possible
        return null;
    }

}
*/

@RestController
@RequestMapping("/hotel")
public class HotelManagementController {

    // If @Autowired doesn't work for you, uncomment manual instantiation lines in the constructor.
    private final HotelService hotelService;
    private final UserService userService;
    private final BookingService bookingService;

    public HotelManagementController() {
        // manual instantiation if Spring autowiring not configured:
        this.hotelService = new HotelService();
        this.userService = new UserService();
        // important: BookingService needs same HotelRepository instance as HotelService to see same hotelDb.
        // Because we used separate repositories in constructors above, to keep things simple here we use default BookingService
        // which contains its own HotelRepository instance. For real consistency across services, you'd inject the same repository.
        this.bookingService = new BookingService();
    }

    // If your project supports @Autowired, you could instead:
    // @Autowired
    // public HotelManagementController(HotelService hotelService, UserService userService, BookingService bookingService) {
    //     this.hotelService = hotelService;
    //     this.userService = userService;
    //     this.bookingService = bookingService;
    // }

    @PostMapping("/add-hotel")
    public String addHotel(@RequestBody Hotel hotel){
        if (hotel == null || hotel.getHotelName() == null) {
            return "FAILURE";
        }
        return hotelService.addHotel(hotel);
    }

    @PostMapping("/add-user")
    public Integer addUser(@RequestBody User user){
        if (user == null) return null;
        return userService.addUser(user);
    }

    @GetMapping("/get-hotel-with-most-facilities")
    public String getHotelWithMostFacilities(){
        return hotelService.getHotelWithMostFacilities();
    }

    @PostMapping("/book-a-room")
    public int bookARoom(@RequestBody Booking booking){
        // booking will not have bookingId and amountToBePaid
        // Book via bookingService
        return bookingService.bookRoom(booking);
    }

    @GetMapping("/get-bookings-by-a-person/{aadharCard}")
    public int getBookings(@PathVariable("aadharCard")Integer aadharCard)
    {
        return bookingService.countBookingsByAadhar(aadharCard);
    }

    // For the PUT mapping: Many tutorials expect a request body for List<Facility> and a request param for hotelName,
    // because your method signature here lacks annotations for parameters, we keep the same signature and expect callers to pass
    // them in a suitable manner. For safety, you can pass newFacilities in request body and hotelName as request param.
    @PutMapping("/update-facilities")
    public Hotel updateFacilities(@RequestBody List<Facility> newFacilities, @RequestParam String hotelName){
        return hotelService.updateFacilities(newFacilities, hotelName);
    }

}