package com.sofka.technical.test.service.implement;

import com.sofka.technical.test.exception.MovementException;
import com.sofka.technical.test.exception.ResourceNotFoundException;
import com.sofka.technical.test.model.Account;
import com.sofka.technical.test.model.Movement;
import com.sofka.technical.test.model.dto.MovementDTO;
import com.sofka.technical.test.model.dto.ReportDTO;
import com.sofka.technical.test.model.types.MovementType;
import com.sofka.technical.test.repository.AccountRepository;
import com.sofka.technical.test.repository.MovementRepository;
import com.sofka.technical.test.service.MovementService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class MovementServiceImplementation implements MovementService {

    private final MovementRepository movementRepository;
    private final AccountRepository accountRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Movement> findAll() {
        return movementRepository.findAll();
    }

    @Override
    @Transactional
    public Movement save(Movement movement) {
        try {
            return movementRepository.save(movement);
        } catch (DataIntegrityViolationException e) {
            throw new MovementException("Error al guardar el movimiento: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public Movement create(MovementDTO movementDTO) {
        validateMovementDTO(movementDTO);

        Account account = accountRepository.findByAccountNumber(movementDTO.getNumeroCuenta()).orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada"));
        Movement movement = createMovementFromDTO(movementDTO, account);

        if (movement.getValue().compareTo(BigDecimal.ZERO) < 0) {
            movement=processDebitMovement(movement, account);
        } else {
            processCreditMovement(movement, account);
        }

        return movementRepository.save(movement);
    }

    @Override
    @Transactional
    public void delete(String id) {
        try {
            Movement movement = findById(id);
            movementRepository.delete(movement);
        } catch (Exception e) {
            throw new MovementException("Error al eliminar el movimiento con ID: " + id);
        }
    }

    @Override
    public Movement findById(String id) {
        return movementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movimiento con ID: " + id + " no encontrado"));
    }

    @Override
    @Transactional
    public Movement update(String id, Movement movement) {
        Movement existingMovement = findById(id);
        movement.setId(existingMovement.getId());
        return movementRepository.save(movement);
    }

    @Override
    public Optional<BigDecimal> getBalance(String accountId) {
        log.info("accountId: {}", accountId);
        Optional<BigDecimal> test = movementRepository.getBalance(accountId);
        return test;
    }

    @Override
    public Optional<BigDecimal> getBalanceDebit(String accountId, Date date) {
        return Optional.ofNullable(movementRepository.getBalanceDebit(accountId, date)
                .orElseThrow(() -> new ResourceNotFoundException("Movimiento con ID: " + accountId + " no encontrado")));
    }

    private void validateMovementDTO(MovementDTO movementDTO) {
        if (movementDTO.getValor() == null || movementDTO.getValor().compareTo(BigDecimal.ZERO) == 0) {
            throw new MovementException("El valor del movimiento no puede ser nulo ni 0");
        }
    }

    private Movement createMovementFromDTO(MovementDTO movementDTO, Account account) {
        return Movement.builder()
                .value(movementDTO.getValor())
                .description(movementDTO.getDescripcion())
                .movementDate(new Date())
                .account(account)
                .build();
    }

    private Movement processDebitMovement(Movement movement, Account account) {
        BigDecimal balance = getBalance(account.getId())
                .orElseThrow(() -> new MovementException("Saldo no disponible"));

        BigDecimal newBalance = balance.add(movement.getValue());
        if (newBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new MovementException("Saldo no disponible");
        }
        movement.setBalance(newBalance);
        movement.setMovementType(MovementType.DEBITO);
        return movement;
    }

    private Movement processCreditMovement(Movement movement, Account account) {
        BigDecimal balance = getBalance(account.getId()).orElse(BigDecimal.ZERO);
        movement.setMovementType(MovementType.CREDITO);
        movement.setBalance(balance.add(movement.getValue()));
        return movement;
    }


    @Override
    public List<ReportDTO> getMovements(String fechaDesde, String fechaHasta) {
        SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
        Date fromDate;
        try {
            fromDate = format.parse(fechaDesde);
            Date toDate = format.parse(fechaHasta);
            return movementRepository.getMovements(fromDate, toDate);
        } catch (ParseException e) {
            throw new MovementException("El formato de Fechas es Incorrecto Intente con 'dd-MM-yyyy'");
        }
    }


}
