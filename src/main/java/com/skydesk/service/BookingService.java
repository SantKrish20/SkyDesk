package com.skydesk.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skydesk.repository.BookingRepository;
import com.skydesk.repository.FlightRepository;
import com.skydesk.model.Booking;
import com.skydesk.model.Flight;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    @Autowired
    BookingRepository bookingRepo;
    @Autowired
    FlightRepository flightRepo;

    public Booking requestBooking(Booking booking){
        Optional<Flight> flight = flightRepo.findById(booking.getFlightId());
        
        if(flight.isPresent()){
            Flight f = flight.get();
            if(f.getAvailableSeats()>0){

                f.setAvailableSeats(f.getAvailableSeats()-1);
                flightRepo.save(f);
                booking.setStatus("PENDING");
                return bookingRepo.save(booking);
            }
        }

        return null;
    }

    public List<Booking> getBookings(){
        return bookingRepo.findAll();
    }

    public Booking approveBooking(int id){
        Optional<Booking> booking = bookingRepo.findById(id);

        if(booking.isPresent()){
            Booking b = booking.get();
            b.setStatus("APPROVED");
            return bookingRepo.save(b);
        }
        return null;
    }

    public Booking rejectBooking(int id){
        Optional<Booking> booking = bookingRepo.findById(id);

        if(booking.isPresent()){
            Booking b = booking.get();
            b.setStatus("REJECTED");
            return bookingRepo.save(b);
        }
        return null;
    }
}