package com.skydesk.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.skydesk.model.Flight;
import java.util.List;

public interface FlightRepository extends JpaRepository<Flight,Integer>{

    List<Flight> findBySourceAndDestination(String source,String destination);

}