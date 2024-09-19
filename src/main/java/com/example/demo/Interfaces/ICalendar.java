package com.example.demo.Interfaces;

import java.util.List;

import com.example.demo.entities.Calendar;





public interface ICalendar {

	List<Calendar> getAllEvents();

	void deleteEventById(Long eventId);

}
