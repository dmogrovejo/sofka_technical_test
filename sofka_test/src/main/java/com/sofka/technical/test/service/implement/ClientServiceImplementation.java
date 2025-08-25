package com.sofka.technical.test.service.implement;

import com.sofka.technical.test.exception.ResourceNotFoundException;
import com.sofka.technical.test.model.Client;
import com.sofka.technical.test.repository.ClientRepository;
import com.sofka.technical.test.service.ClientService;
import lombok.AllArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ClientServiceImplementation implements ClientService {

    private final ClientRepository clientRepository;

    @Override
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @Override
    public Client findById(String id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client with ID: " + id + " Not Found!"));
    }

    @Override
    public Client save(Client client) {
        try {
            return clientRepository.save(client);
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException("Client with id " + client.getId() + " already exists");
        }
    }

    @Override
    public Client update(String id, Client client) {
        // Verificar que el cliente exista
        findById(id);
        client.setId(id);
        return save(client);
    }

    @Override
    public void delete(String id) {
        Client client = findById(id);
        clientRepository.delete(client);
    }

    @Override
    public Optional<Client> findByName(String name) {
        return clientRepository.findByName(name);
    }
}
