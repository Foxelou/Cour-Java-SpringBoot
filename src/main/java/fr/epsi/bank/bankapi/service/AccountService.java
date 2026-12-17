package fr.epsi.bank.bankapi.service;

import fr.epsi.bank.bankapi.controller.AccountController;
import fr.epsi.bank.bankapi.dto.Account;
import fr.epsi.bank.bankapi.dto.Operation;
import fr.epsi.bank.bankapi.repository.AccountRepository;
import fr.epsi.bank.bankapi.repository.OperationRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountService {
    private final AccountRepository accountRepository;
    private final OperationRepository operationRepository;

    public AccountService(AccountRepository accountRepository, OperationRepository operationRepository) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
    }

    public List<Account> list() {
        return accountRepository.findAll();
    }

    public Account findById(Long id) {
        return accountRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte introuvable (id : " + id + " )"));
    }

    public Account create(AccountController.AccountRequest account) {
        return accountRepository.save(new Account(accountRepository.count() + 1, account.iban(), account.ownerName(), BigDecimal.ZERO));
    }

    public void delete(Long id) {
        if (findById(id) != null) {
            accountRepository.deleteById(id);
        }
    }
}
