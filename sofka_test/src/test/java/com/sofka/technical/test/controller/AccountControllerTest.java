package com.sofka.technical.test.controller;

import com.sofka.technical.test.model.Account;
import com.sofka.technical.test.model.dto.AccountDTO;
import com.sofka.technical.test.model.types.AccountType;
import com.sofka.technical.test.service.AccountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class AccountControllerTest {

    @Mock
    private AccountService accountService;

    @InjectMocks
    private AccountController accountController;

    private Account account;
    private AccountDTO accountDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        
        account = new Account();
        account.setId("1");
        account.setAccountNumber("12345");
        account.setAccountType(AccountType.AHORROS);
        account.setInitialBalance(new BigDecimal("1000.0"));
        account.setState(true);
        
        accountDTO = new AccountDTO();
        accountDTO.setNumeroCuenta("12345");
        accountDTO.setTipo(AccountType.AHORROS);
        accountDTO.setSaldoInicial(new BigDecimal("1000.0"));
        accountDTO.setCliente("1");
    }

    @Test
    void getAllAccounts_ShouldReturnListOfAccounts() {
        // Arrange
        when(accountService.findAll()).thenReturn(Arrays.asList(account));
        
        // Act
        ResponseEntity<List<Account>> response = accountController.getAll();
        
        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        verify(accountService, times(1)).findAll();
    }

    @Test
    void getAccountById_ShouldReturnAccount() {
        // Arrange
        when(accountService.findById(anyString())).thenReturn(account);
        
        // Act
        ResponseEntity<Account> response = accountController.findById("1");
        
        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("1", response.getBody().getId());
        verify(accountService, times(1)).findById("1");
    }

    @Test
    void createAccount_ShouldReturnCreatedAccount() {
        // Arrange
        when(accountService.create(any(AccountDTO.class))).thenReturn(account);
        
        // Act
        Account result = accountController.create(accountDTO);
        
        // Assert
        assertNotNull(result);
        assertEquals("1", result.getId());
        verify(accountService, times(1)).create(any(AccountDTO.class));
    }

    @Test
    void updateAccount_ShouldReturnUpdatedAccount() {
        // Arrange
        when(accountService.update(anyString(), any(Account.class))).thenReturn(account);
        
        // Act
        Account result = accountController.update(account, "1");
        
        // Assert
        assertNotNull(result);
        assertEquals("1", result.getId());
        verify(accountService, times(1)).update(anyString(), any(Account.class));
    }

    @Test
    void deleteAccount_ShouldCallDeleteMethod() {
        // Act
        accountController.delete("1");
        
        // Assert
        verify(accountService, times(1)).delete("1");
    }
}
