package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.services.EmailServiceImpl;



@RestController
@RequestMapping("/mail")
@CrossOrigin(origins = "http://localhost:4200")
public class MailRestController {
    @Autowired
    private EmailServiceImpl emailService;

   @PostMapping("/send-from-TYM")
    public void sendMail(@RequestParam("to") String to,
                         @RequestParam("subject") String subject, @RequestParam("body") String body) {
       System.out.println("mail en cours");
       emailService.sendSimpleEmail(to, subject, body);
       System.out.println("mail sent");

   }
}
