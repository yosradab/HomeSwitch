package com.example.demo.Interfaces;

import java.util.List;
import java.util.Optional;

import com.example.demo.entities.Client;

public interface IClientService {

	Client addClient(Client client);

	void deleteClient(Long id);

	List<Client> getAllClients();

	Client updatePaymentStatus(Long id, boolean hasPaid);

	Client getClientById(Long id);








	}
