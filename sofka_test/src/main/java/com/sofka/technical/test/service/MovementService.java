package com.sofka.technical.test.service;

import com.sofka.technical.test.model.Movement;
import com.sofka.technical.test.model.dto.MovementDTO;
import com.sofka.technical.test.model.dto.ReportDTO;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface MovementService {

    List<Movement> findAll();

    Movement save(Movement movement);
    
    Movement create(MovementDTO movementDTO);

    void delete(String id);

    Movement findById(String id);
    
    Movement update(String id, Movement movement);
    
    Optional<BigDecimal> getBalance(String accountId);

    Optional<BigDecimal> getBalanceDebit(String accountId, Date dateMovement);

    List<ReportDTO> getMovements(String fromDate, String toDate);


}
