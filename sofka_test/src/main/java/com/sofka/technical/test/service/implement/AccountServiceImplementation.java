package com.sofka.technical.test.service.implement;

import com.sofka.technical.test.exception.AccountException;
import com.sofka.technical.test.exception.ResourceNotFoundException;
import com.sofka.technical.test.model.Account;
import com.sofka.technical.test.model.Movement;
import com.sofka.technical.test.model.Client;
import com.sofka.technical.test.model.dto.AccountDTO;
import com.sofka.technical.test.model.types.MovementType;
import com.sofka.technical.test.repository.AccountRepository;
import com.sofka.technical.test.repository.MovementRepository;
import com.sofka.technical.test.service.AccountService;
import com.sofka.technical.test.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;


@Service
@RequiredArgsConstructor
public class AccountServiceImplementation implements AccountService {

    private final AccountRepository accountRepository;
    private final MovementRepository movementRepository;
    private final ClientService clientService;

    @Override
    public List<Account> findAll() {
        return accountRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Account findById(String id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta con ID: " + id + " No Encontrada!"));
    }

    @Override
    @Transactional
    public Account create(AccountDTO accountDTO) {
        validateAccountDTO(accountDTO);

        try {
            Client client = clientService.findByName(accountDTO.getCliente())
                    .orElseThrow(() -> new ResourceNotFoundException("Cliente con nombre: " + accountDTO.getCliente() + " no encontrado!"));
            System.out.println(client.toString());
            Account account = createAccountFromDTO(accountDTO, client);
            System.out.println(account.toString());
            account = accountRepository.save(account);
            
            movementRepository.save( createInitialMovement(account));
            return account;
            
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException("La cuenta: " + accountDTO + " ya existe");
        }
    }

    @Override
    @Transactional
    public Account update(String id, Account account) {
        Account existingAccount = accountRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cuenta con ID: " + id + " No Encontrada!"));
        account.setId(existingAccount.getId());
        return accountRepository.save(account);
    }

    @Override
    @Transactional
    public void delete(String id) {
        Account account = accountRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cuenta con ID: " + id + " No Encontrada!"));
        try {
            accountRepository.delete(account);
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException("La Cuenta con ID: " + id + " NO HA PODIDO SER ELIMINADA");
        }
    }

    @Override
    public Account findByAccountNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber).orElseThrow(
                () -> new ResourceNotFoundException("Cuenta con número: " + accountNumber + " no encontrado!")
        );
    }

    private void validateAccountDTO(AccountDTO accountDTO) {
        if (accountDTO.getSaldoInicial().compareTo(BigDecimal.ZERO) <= 0) {
            throw new AccountException(
                    "Saldo Inicial " + accountDTO.getSaldoInicial() + ". Tiene que ser un valor positivo");
        }
        if (accountDTO.getNumeroCuenta() == null || accountDTO.getNumeroCuenta().isEmpty()) {
            throw new AccountException("El campo NUMERO DE CUENTA no puede ser nulo");
        }
    }

    private Account createAccountFromDTO(AccountDTO accountDTO, Client client) {
        return Account.builder()
                .accountNumber(accountDTO.getNumeroCuenta())
                .initialBalance(accountDTO.getSaldoInicial())
                .accountType(accountDTO.getTipo())
                .client(client)
                .state(accountDTO.isEstado())
                .build();
    }



    private Movement createInitialMovement(Account account) {
        return Movement.builder()
                .balance(account.getInitialBalance())
                .value(account.getInitialBalance())
                .description("Ingreso Inicial por Apertura de Cuenta")
                .movementDate(new Date())
                .account(account)
                .movementType(MovementType.CREDITO)
                .build();
    }


}
