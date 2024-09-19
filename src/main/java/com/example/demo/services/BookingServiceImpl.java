package com.example.demo.services;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.Interfaces.IBookingService;
import com.example.demo.Repositories.BookingRepository;
import com.example.demo.entities.Booking;



public class BookingServiceImpl implements IBookingService {
	
	 @Autowired
	    private BookingRepository bookingRepository;

	    public List<Booking> getAvailableBookings(Long idClient) {
	        return bookingRepository.findAvailableBookings(idClient);
	    }

		@Override
		public List<Booking> getAllBookings() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public Booking getBookingById(Long id) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public Booking createBooking(Booking booking) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public Booking updateBooking(Long id, Booking booking) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public void deleteBooking(Long id) {
			// TODO Auto-generated method stub
			
		}

		
}
