package com.example.demo.Repositories;

import java.util.List;



import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.Booking;



@Repository
public interface BookingRepository  extends JpaRepository <Booking, Long> {	
	@Query("SELECT b FROM Booking b WHERE b.clientDemanded.id = :idClientDemanded")
    List<Booking> findByClientDemanded(@Param("idClientDemanded") Long idClientDemanded);

	@Query("SELECT b FROM Booking b WHERE b.approved = true")
    List<Booking> findAvailableBookings(Long idClient);

    
}
