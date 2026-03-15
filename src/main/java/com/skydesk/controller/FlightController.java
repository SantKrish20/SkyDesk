package com.skydesk.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.skydesk.service.FlightService;
import com.skydesk.model.Flight;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class FlightController {
    @Autowired
    FlightService service;

    @PostMapping("/flights")
    public Flight addFlight(@RequestBody Flight flight){
        return service.addFlight(flight);
    }

    @GetMapping("/flights/search")
    public List<Flight> searchFlights(@RequestParam String source,@RequestParam String destination){
        return service.searchFlights(source,destination);
    }
}