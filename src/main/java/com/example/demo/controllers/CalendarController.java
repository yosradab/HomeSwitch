package com.example.demo.controllers;

import java.time.LocalDate;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Interfaces.ICalendar;
import com.example.demo.Interfaces.IUserService;
import com.example.demo.Repositories.CalendarBookingRepository;
import com.example.demo.Repositories.UserRepository;
import com.example.demo.entities.Calendar;
import com.example.demo.entities.User;


@Transactional


@RestController
@RequestMapping("/api")
public class CalendarController {
	 @Autowired
	    CalendarBookingRepository calendarBookingRepository;

	    @Autowired
	    ICalendar calendarService;

	    @Autowired
	    IUserService userService;
	    @Autowired UserRepository ur;
	    @PersistenceContext
	    @Autowired
	    private EntityManager entityManager;
	   
	    

	    public void saveEntity(User user) {
	        entityManager.merge(user);
	    }

	    @GetMapping("/getCalendarEvents")
	    public ResponseEntity<List<Calendar>> getCalendarEvents() {
	        List<Calendar> events = calendarBookingRepository.findAll();
	        return ResponseEntity.ok(events);
	    }

	    @GetMapping("/getCalendarEvent/{id}")
	    public ResponseEntity<List<Calendar>> getCalendarEvents(@PathVariable int id) {
	        List<Calendar> events = calendarBookingRepository.findByUserId(id);
	        System.out.print("------------------------------"+events.toString());
	        return ResponseEntity.ok(events);
	    }

	    @PostMapping("/addCalendarEvent/{id}")
	    public ResponseEntity<String> addCalendarEvent(@RequestBody Calendar event, @PathVariable Integer id) {
	        System.out.print(event + "+++++++++++++++");
	        User user = userService.retrieveUser(id);
	        User attachedUser = entityManager.merge(user);

	        // Set the attached user to the calendar entity
	        event.setUser(attachedUser);

	       calendarBookingRepository.save(event);
	        return ResponseEntity.ok("Rendez-vous ajouté ");  
 
	    }
	    @GetMapping("/searchUserByDateDebut")
	    public ResponseEntity<List<Calendar>> searchUserByDateDebut(@RequestParam String date) {
	        LocalDate dateDebut = LocalDate.parse(date);
	        List<Calendar> events = calendarBookingRepository.findByDateDebut(dateDebut);
	        return ResponseEntity.ok(events);
	    }	 
	    @GetMapping("/searchUserByEventName")
	    public ResponseEntity<List<Calendar>> searchUserByEventName(@RequestParam String cause) {
	        List<Calendar> events = calendarBookingRepository.findByCause(cause);
	        return ResponseEntity.ok(events);
	    }
}
