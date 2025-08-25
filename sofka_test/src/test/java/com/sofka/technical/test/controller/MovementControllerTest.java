package com.sofka.technical.test.controller;

import com.sofka.technical.test.model.Account;
import com.sofka.technical.test.model.Movement;
import com.sofka.technical.test.model.dto.MovementDTO;
import com.sofka.technical.test.model.types.AccountType;
import com.sofka.technical.test.model.types.MovementType;
import com.sofka.technical.test.service.MovementService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class MovementControllerTest {

    @Mock
    private MovementService movementService;

    @InjectMocks
    private MovementController movementController;

    private Movement movement;
    private MovementDTO movementDTO;
    private Account account;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        account = new Account();
        account.setId("1");
        account.setAccountNumber("12345");
        account.setAccountType(AccountType.AHORROS);
        account.setInitialBalance(new BigDecimal("1000.0"));
        account.setState(true);

        movement = new Movement();
        movement.setId("1");
        movement.setAccount(account);
        movement.setMovementType(MovementType.CREDITO);
        movement.setValue(new BigDecimal("100.0"));
        movement.setBalance(new BigDecimal("1100.0"));
        movement.setMovementDate(new Date());
        
        movementDTO = new MovementDTO();
        movementDTO.setNumeroCuenta("12345");
        movementDTO.setValor(new BigDecimal("100.0"));
        movementDTO.setDescripcion("Se ingresa un valor de prueba");
    }

    @Test
    void getAllMovements_ShouldReturnListOfMovements() {
        // Arrange
        when(movementService.findAll()).thenReturn(Arrays.asList(movement));
        
        // Act
        List<Movement> result = movementController.getAll();
        
        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(movementService, times(1)).findAll();
    }

    @Test
    void getMovementById_ShouldReturnMovement() {
        // Arrange
        when(movementService.findById(anyString())).thenReturn(movement);
        
        // Act
        Movement result = movementController.findById("1");
        
        // Assert
        assertNotNull(result);
        assertEquals("1", result.getId());
        verify(movementService, times(1)).findById("1");
    }

    @Test
    void createMovement_ShouldReturnCreatedMovement() {
        // Arrange
        when(movementService.create(any(MovementDTO.class))).thenReturn(movement);
        
        // Act
        Movement result = movementController.create(movementDTO);
        
        // Assert
        assertNotNull(result);
        assertEquals("1", result.getId());
        verify(movementService, times(1)).create(any(MovementDTO.class));
    }

    @Test
    void updateMovement_ShouldReturnUpdatedMovement() {
        // Arrange
        when(movementService.update(anyString(), any(Movement.class))).thenReturn(movement);
        
        // Act
        Movement result = movementController.update(movement, "1");
        
        // Assert
        assertNotNull(result);
        assertEquals("1", result.getId());
        verify(movementService, times(1)).update(anyString(), any(Movement.class));
    }

    @Test
    void deleteMovement_ShouldCallDeleteMethod() {
        // Act
        movementController.delete("1");
        
        // Assert
        verify(movementService, times(1)).delete("1");
    }
}
