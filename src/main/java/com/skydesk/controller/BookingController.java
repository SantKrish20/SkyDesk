package com.skydesk.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.skydesk.service.BookingService;
import com.skydesk.model.Booking;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class BookingController {
    @Autowired
    BookingService service;

    @PostMapping("/bookings")
    public Booking requestBooking(@RequestBody Booking booking){
        return service.requestBooking(booking);
    }

    @GetMapping("/bookings")
    public List<Booking> getBookings(){
        return service.getBookings();
    }

    @PutMapping("/bookings/{id}/approve")
    public Booking approve(@PathVariable int id){
        return service.approveBooking(id);
    }

    @PutMapping("/bookings/{id}/reject")
    public Booking reject(@PathVariable int id){
        return service.rejectBooking(id);
    }
}