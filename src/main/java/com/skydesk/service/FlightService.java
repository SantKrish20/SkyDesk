package com.skydesk.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.skydesk.repository.FlightRepository;
import com.skydesk.model.Flight;

import java.util.List;

@Service
public class FlightService {
    @Autowired
    FlightRepository repo;

    public Flight addFlight(Flight flight){
        flight.setAvailableSeats(flight.getTotalSeats());
        return repo.save(flight);
    }

    public List<Flight> searchFlights(String source,String destination){
        return repo.findBySourceAndDestination(source,destination);
    }
}