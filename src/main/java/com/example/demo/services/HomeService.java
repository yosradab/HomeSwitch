package com.example.demo.services;

import java.util.List;

import org.apache.velocity.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repositories.HomeRepository;
import com.example.demo.entities.Client;
import com.example.demo.entities.Home;

@Service
public class HomeService {
    @Autowired
    private HomeRepository homeRepository;
    
    public Home addHome(Home home) {
        return homeRepository.save(home);
    }
    
   
   
  
}
