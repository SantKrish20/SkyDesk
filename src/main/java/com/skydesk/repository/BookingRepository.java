package com.skydesk.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.skydesk.model.Booking;

public interface BookingRepository extends JpaRepository<Booking,Integer>{
	
}