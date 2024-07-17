package com.example.demo.services;

import java.util.List;

import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.Interfaces.IClientService;
import com.example.demo.Repositories.ClientRepository;
import com.example.demo.entities.Client;
import com.example.demo.entities.User;



	@Service
	public class ClientServiceImpl implements IClientService {
		
		 @Autowired
		ClientRepository cr;

		 @Override
		    public Client addClient (Client  client) {
		   
		        return cr.save(client);
		    }
		 	 @Override
		    public void deleteClient(Long id) {
			 cr.deleteById(id);
		    }
			@Override
		    public List<Client> getAllClients() {
		        return cr.findAll();
		    }
			@Override
			 public Client getClientById(Long id) {
			        return cr.findById(id).orElse(null);
			    }
		    
			   @GetMapping("/email/{email}")
			    public Client findByEmail(@PathVariable String email) {
			        return cr.findByEmail(email);
			    }
			@Override
			public Client updatePaymentStatus(Long id, boolean hasPaid) {
				// TODO Auto-generated method stub
				return null;
			}
	
}
