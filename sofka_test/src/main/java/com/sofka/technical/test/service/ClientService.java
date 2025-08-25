package com.sofka.technical.test.service;

import com.sofka.technical.test.model.Client;

import java.util.List;
import java.util.Optional;

public interface ClientService {

    List<Client> findAll();
    
    Client findById(String id);
    
    Client save(Client client);
    
    Client update(String id, Client client);
    
    void delete(String id);
    
    Optional<Client> findByName(String name);
}
