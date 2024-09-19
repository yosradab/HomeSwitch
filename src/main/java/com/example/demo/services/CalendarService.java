package com.example.demo.services;

import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Interfaces.ICalendar;
import com.example.demo.Repositories.CalendarBookingRepository;
import com.example.demo.entities.Calendar;




@Service
public class CalendarService implements ICalendar {

	
	@Autowired
	CalendarBookingRepository calendarRepository;
	
	    
@Override
	    public List<Calendar> getAllEvents() {
	        return calendarRepository.findAll();
	    }
@Override
	    public void deleteEventById(Long eventId) {
	    	calendarRepository.deleteById(eventId);
	    }
}
