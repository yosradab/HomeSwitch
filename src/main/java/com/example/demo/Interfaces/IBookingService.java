package com.example.demo.Interfaces;

import java.util.List;

import com.example.demo.entities.Booking;



public interface IBookingService {
	 List<Booking> getAllBookings();
	    
	    List<Booking> getAvailableBookings(Long idClient);
	    
	    Booking getBookingById(Long id);
	    
	    Booking createBooking(Booking booking);
	    
	    Booking updateBooking(Long id, Booking booking);
	   // List<Booking> getBookingBySpecialist(Long idClient);
	    
	    void deleteBooking(Long id);

}
