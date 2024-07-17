package com.example.demo.controllers;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Interfaces.IClientService;
import com.example.demo.Repositories.ClientRepository;
import com.example.demo.authentication.AuthenticationRequest;
import com.example.demo.entities.Client;


import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/clients")
@CrossOrigin(origins = "http://localhost:4200")
public class ClientRestController {
	@Autowired

	  private  IClientService Clientsr  ;
	@Autowired

	  private  ClientRepository Clientr  ;

    @GetMapping("getAllClientsPosts")
    public List<Client> getAllClients() {
        return Clientsr.getAllClients();
    }

    @GetMapping("findClientbyId/{id}")
    public Client getClientById(@PathVariable Long id) {
        return Clientsr.getClientById(id);
    }

    @PostMapping("AddClient")
    public Client createClient(@RequestBody Client client) {
        return Clientsr.addClient(client);
    }

    @PutMapping("/{id}/pay")
    public Client updatePaymentStatus(@PathVariable Long id, @RequestParam boolean hasPaid) {
        return Clientsr.updatePaymentStatus(id, hasPaid);
    }

    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id) {
    	Clientsr.deleteClient(id);
    }
 
    @GetMapping("/email/{email}")
    public Client getsClientByEmail(@PathVariable String email) {

        return Clientr.findByEmail(email);
    }
  

    }

