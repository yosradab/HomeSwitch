package com.example.demo.controllers;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Repositories.BookingRepository;
import com.example.demo.Repositories.ClientRepository;
import com.example.demo.authentication.AuthenticationRequest;
import com.example.demo.entities.Booking;
import com.example.demo.entities.Client;

@RestController
@RequestMapping("/bookings")
@CrossOrigin(origins = "http://localhost:4200")

public class BookingController {
    
   
    @Autowired
    BookingRepository bookrepo;
    @Autowired
    ClientRepository cr;
   
   
    @PostMapping("/DemandBookingHome/{emailClient}/{clientID}")
    public ResponseEntity<String> DemandBookingHome(@RequestBody Booking booking, @PathVariable String emailClient,@PathVariable Long clientID, AuthenticationRequest authentication) {
    	 Client clientConnected = cr.findByEmail(emailClient);
    	 Client clientDemanded = cr.findById(clientID).orElse(null);
    	 
        booking.setClientDemanded(clientDemanded);
        booking.setClientConnected(clientConnected);
        bookrepo.save(booking);
        cr.save(clientConnected);
        cr.save(clientDemanded);
        return ResponseEntity.ok("Rendez-vous ajouté et spécialiste et client attribués avec succès.");  
    	 
    	 }
    @PutMapping("/approve-booking/{id}")
    public ResponseEntity<String> approveBooking(@PathVariable Long id) {
        Optional<Booking> optionalBooking = bookrepo.findById(id);
        if (optionalBooking.isPresent()) {
            Booking booking = optionalBooking.get();
            booking.setApproved(true);
            bookrepo.save(booking);
            return ResponseEntity.ok("Booking with ID " + id + " has been approved.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Booking with ID " + id + " not found.");
        }
    }

    @PutMapping("/deny-booking/{id}")
    public void denyBooking(@PathVariable Long id) {
        System.out.println(id+"--------------");
        bookrepo.deleteById(id) ;
    }

    @GetMapping("/getBookingsByClientId/{idClient}")
    public ResponseEntity<List<Booking>> getBookingsByClientId(@PathVariable Long idClient) {
   	 Client client = cr.findById(idClient).orElse(null);
  
        Long idClientDemanded = idClient;  

        List<Booking> bookings = bookrepo.findByClientDemanded(idClientDemanded);

       
        return ResponseEntity.ok(bookings);
    }
    
    @GetMapping("/getAllBookings")
    public ResponseEntity<List<Booking>> getAllBookings() {
        List<Booking> bookings = bookrepo.findAll();
        return ResponseEntity.ok().body(bookings);
    }

   /* @GetMapping("/bookings/{idClient}")
    public ResponseEntity<List<Booking>> getBookingsByClientId(@PathVariable Long idClient) {
        List<Booking> bookings = bookrepo.findByClientId(idClient);
        return ResponseEntity.ok(bookings);
    }*/
    
    @GetMapping("/getavailableBookings/{idClient}")
    public List<Booking> getavailableBookings(@PathVariable Long idClient) {
        return bookrepo.findAvailableBookings(idClient);
    }
   /* @GetMapping("/getBookingsBySpecialist/{idClient}")
    public List<Booking> getBookingsBySpecialist(@PathVariable Long idClient) {
        return bookrepo.findBySpecialistId(idClient);
    }
    */
    @PutMapping("/Update-booking/{id}")
    public Booking updateBooking(@PathVariable Long id, @RequestBody Booking booking ) {
    	
        return bookrepo.save(booking);
    }

    @DeleteMapping("/delete-Booking/{id}")
    public void deleteBookingById(@PathVariable Long id) {
    	bookrepo.deleteById(id);
    }




}
