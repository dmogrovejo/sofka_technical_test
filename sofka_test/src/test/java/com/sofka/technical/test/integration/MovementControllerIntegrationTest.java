package com.sofka.technical.test.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sofka.technical.test.model.Account;
import com.sofka.technical.test.model.Movement;
import com.sofka.technical.test.model.dto.MovementDTO;
import com.sofka.technical.test.model.types.AccountType;
import com.sofka.technical.test.model.types.MovementType;
import com.sofka.technical.test.repository.AccountRepository;
import com.sofka.technical.test.repository.MovementRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.ResultActions;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class MovementControllerIntegrationTest extends AbstractIntegrationTest {

    @Autowired
    private MovementRepository movementRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Account testAccount;

    @BeforeEach
    void setup() {
        movementRepository.deleteAll();
        accountRepository.deleteAll();
        
        // Crear una cuenta de prueba
        testAccount = new Account();
        testAccount.setAccountNumber("12345");
        testAccount.setAccountType(AccountType.AHORROS);
        testAccount.setInitialBalance(new BigDecimal(1000.0));
        testAccount.setState(true);
        testAccount = accountRepository.save(testAccount);
    }

    @Test
    void createMovement_ShouldReturnCreatedMovement() throws Exception {
        // given
        MovementDTO movementDTO = new MovementDTO();
        movementDTO.setNumeroCuenta(testAccount.getAccountNumber());
        movementDTO.setValor(new BigDecimal("100.0"));
        movementDTO.setDescripcion("Se ingresa un valor de prueba");

        // when
        ResultActions response = mockMvc.perform(post("/api/movimientos/")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(movementDTO)));

        // then
        response.andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.movementType", is(MovementType.CREDITO)));
    }

    @Test
    void getAllMovements_ShouldReturnListOfMovements() throws Exception {
        // given
        Movement movement1 = createTestMovement("Deposito", 100.0, 1100.0);
        Movement movement2 = createTestMovement("Retiro", 50.0, 1050.0);
        
        movementRepository.saveAll(List.of(movement1, movement2));

        // when
        ResultActions response = mockMvc.perform(get("/api/movimientos/"));

        // then
        response.andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()", is(2)));
    }

    @Test
    void getMovementById_ShouldReturnMovement() throws Exception {
        // given
        Movement savedMovement = createTestMovement("Deposito", 100.0, 1100.0);
        savedMovement = movementRepository.save(savedMovement);

        // when
        ResultActions response = mockMvc.perform(get("/api/movimientos/{id}", savedMovement.getId()));

        // then
        response.andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.movementType", is(savedMovement.getMovementType())));
    }

    @Test
    void updateMovement_ShouldReturnUpdatedMovement() throws Exception {
        // given
        Movement savedMovement = createTestMovement("Deposito", 100.0, 1100.0);
        savedMovement = movementRepository.save(savedMovement);
        
        savedMovement.setValue(new BigDecimal("200.0"));
        savedMovement.setBalance(new BigDecimal("1200.0"));

        // when
        ResultActions response = mockMvc.perform(put("/api/movimientos/{id}", savedMovement.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(savedMovement)));

        // then
        response.andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.amount", is(200.0)));
    }

    @Test
    void deleteMovement_ShouldReturnNoContent() throws Exception {
        // given
        Movement savedMovement = createTestMovement("Deposito", 100.0, 1100.0);
        savedMovement = movementRepository.save(savedMovement);

        // when
        ResultActions response = mockMvc.perform(delete("/api/movimientos/{id}", savedMovement.getId()));

        // then
        response.andDo(print())
                .andExpect(status().isNoContent());
    }

    private Movement createTestMovement(String type, double amount, double balance) {
        Movement movement = new Movement();
        movement.setAccount(testAccount);
        movement.setMovementType(MovementType.CREDITO);
        movement.setValue(new BigDecimal(amount));
        movement.setBalance(new BigDecimal(balance));
        movement.setMovementDate(new Date());
        return movement;
    }
}
