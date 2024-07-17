package com.example.demo.controllers;

import com.example.demo.Repositories.ClientRepository;
import com.example.demo.Repositories.UserRepository;
import com.example.demo.authentication.AuthenticationRequest;
import com.example.demo.entities.Client;
import com.example.demo.entities.PaymentIntentDto;
import com.example.demo.entities.User;
import com.example.demo.services.PaymentService;
import com.example.demo.services.UserServiceImpl;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;



import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/stripe")
@CrossOrigin(origins = "http://localhost:4200")
public class StripeRestController {



    @Autowired
    PaymentService paymentService;
    @Autowired
    ClientRepository cr;
   
    @PostMapping("payement/{email}/")
    public ResponseEntity<String> payment(@RequestBody PaymentIntentDto paymentIntentDto , @PathVariable String email ,  AuthenticationRequest authentication) throws StripeException {
   	 Client client = cr.findByEmail(email);
     client.isHasPaid();
     paymentIntentDto.setClient(client);
    
        PaymentIntent paymentIntent = paymentService.paymentIntent(paymentIntentDto);
        String paymentStr = paymentIntent.toJson();
        return new ResponseEntity<String>(paymentStr, HttpStatus.OK);

    }

    @PostMapping("confirm/{id}")
    public ResponseEntity<String> confirm(@PathVariable("id") String id) throws StripeException {
        PaymentIntent paymentIntent = paymentService.confirm(id);
        String paymentStr = paymentIntent.toJson();
        return new ResponseEntity<String>(paymentStr, HttpStatus.OK);
    }

    @PostMapping("cancel/{id}")
    public ResponseEntity<String> cancel(@PathVariable("id") String id) throws StripeException {
        PaymentIntent paymentIntent = paymentService.cancel(id);
        String paymentStr = paymentIntent.toJson();
        return new ResponseEntity<String>(paymentStr, HttpStatus.OK);
    }
}
