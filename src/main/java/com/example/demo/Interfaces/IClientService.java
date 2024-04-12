package com.example.demo.Interfaces;

import java.util.List;

import com.example.demo.entities.Client;

public interface IClientService {

	Client addClient(Client client);

	void deleteClient(Long id);

	List<Client> getAllClients();

}
