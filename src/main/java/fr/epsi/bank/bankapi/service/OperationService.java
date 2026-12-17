package fr.epsi.bank.bankapi.service;

import fr.epsi.bank.bankapi.controller.AccountController;
import fr.epsi.bank.bankapi.dto.Account;
import fr.epsi.bank.bankapi.dto.Operation;
import fr.epsi.bank.bankapi.dto.OperationType;
import fr.epsi.bank.bankapi.repository.AccountRepository;
import fr.epsi.bank.bankapi.repository.OperationRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OperationService {

    private final AccountService accountService;
    private final OperationRepository operationRepository;


    public OperationService(AccountService accountService, OperationRepository operationRepository) {
        this.accountService = accountService;
        this.operationRepository = operationRepository;
    }

    // Deposit and withdraw

    public Account deposit(Long id, AccountController.AmountRequest request) {
        Account account = accountService.findById(id);
        if (account != null) {
            Operation operation = new Operation(OperationType.DEPOSIT, request.amount(), account);
            operationRepository.save(operation);
            account.setBalance(account.getBalance().add(request.amount()));
        }
        return account;
    }

    public Account withdraw(Long id, AccountController.AmountRequest request) {
        Account account = accountService.findById(id);
        if (account != null) {
            if (account.getBalance().subtract(request.amount()).compareTo(BigDecimal.ZERO) < 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Solde insuffisant : " + account.getBalance().doubleValue() + " € disponibles");
            } else {
                Operation operation = new Operation(OperationType.WITHDRAW, request.amount(), account);
                operationRepository.save(operation);
                account.setBalance(account.getBalance().subtract(request.amount()));
            }
        }
        return account;
    }

    public List<Operation> operations(Long id) {
        return operationRepository.findOperationsByAccount(accountService.findById(id));
    }
}
