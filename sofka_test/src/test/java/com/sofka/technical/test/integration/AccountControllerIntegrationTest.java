package com.sofka.technical.test.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sofka.technical.test.model.Account;
import com.sofka.technical.test.model.dto.AccountDTO;
import com.sofka.technical.test.model.types.AccountType;
import com.sofka.technical.test.repository.AccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.ResultActions;

import java.math.BigDecimal;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class AccountControllerIntegrationTest extends AbstractIntegrationTest {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        accountRepository.deleteAll();
    }

    @Test
    void createAccount_ShouldReturnCreatedAccount() throws Exception {
        // given
        AccountDTO accountDTO = new AccountDTO();
        accountDTO.setNumeroCuenta("12345");
        accountDTO.setTipo(AccountType.AHORROS);
        accountDTO.setSaldoInicial(new BigDecimal("1000.0"));
        accountDTO.setCliente("1");

        // when
        ResultActions response = mockMvc.perform(post("/api/cuentas/")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(accountDTO)));

        // then
        response.andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accountNumber", is(accountDTO.getNumeroCuenta())))
                .andExpect(jsonPath("$.accountType", is(accountDTO.getTipo())));
    }

    @Test
    void getAllAccounts_ShouldReturnListOfAccounts() throws Exception {
        // given
        Account account1 = new Account();
        account1.setAccountNumber("12345");
        account1.setAccountType(AccountType.AHORROS);
        account1.setInitialBalance(new BigDecimal("1000.0"));
        account1.setState(true);

        Account account2 = new Account();
        account2.setAccountNumber("67890");
        account2.setAccountType(AccountType.CORRIENTE);
        account2.setInitialBalance(new BigDecimal("2000.0"));
        account2.setState(true);

        accountRepository.saveAll(List.of(account1, account2));

        // when
        ResultActions response = mockMvc.perform(get("/api/cuentas/"));

        // then
        response.andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()", is(2)));
    }

    @Test
    void getAccountById_ShouldReturnAccount() throws Exception {
        // given
        Account savedAccount = new Account();
        savedAccount.setAccountNumber("12345");
        savedAccount.setAccountType(AccountType.AHORROS);
        savedAccount.setInitialBalance(new BigDecimal("1000.0"));
        savedAccount.setState(true);
        savedAccount = accountRepository.save(savedAccount);

        // when
        ResultActions response = mockMvc.perform(get("/api/cuentas/{id}", savedAccount.getId()));

        // then
        response.andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber", is(savedAccount.getAccountNumber())));
    }

    @Test
    void updateAccount_ShouldReturnUpdatedAccount() throws Exception {
        // given
        Account savedAccount = new Account();
        savedAccount.setAccountNumber("12345");
        savedAccount.setAccountType(AccountType.AHORROS);
        savedAccount.setInitialBalance(new BigDecimal("1000.0"));
        savedAccount.setState(true);
        savedAccount = accountRepository.save(savedAccount);

        savedAccount.setAccountType(AccountType.CORRIENTE);

        // when
        ResultActions response = mockMvc.perform(put("/api/cuentas/{id}", savedAccount.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(savedAccount)));

        // then
        response.andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accountType", is("Corriente")));
    }

    @Test
    void deleteAccount_ShouldReturnNoContent() throws Exception {
        // given
        Account savedAccount = new Account();
        savedAccount.setAccountNumber("12345");
        savedAccount.setAccountType(AccountType.AHORROS);
        savedAccount.setInitialBalance(new BigDecimal("1000.0"));
        savedAccount.setState(true);
        savedAccount = accountRepository.save(savedAccount);

        // when
        ResultActions response = mockMvc.perform(delete("/api/cuentas/{id}", savedAccount.getId()));

        // then
        response.andDo(print())
                .andExpect(status().isNoContent());
    }
}
