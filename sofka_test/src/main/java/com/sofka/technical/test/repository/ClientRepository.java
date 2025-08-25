package com.sofka.technical.test.repository;

import com.sofka.technical.test.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientRepository  extends JpaRepository<Client, String> {
    Optional<Client> findByName(String name);
}
