package fr.epsi.bank.bankapi.service;

import fr.epsi.bank.bankapi.controller.AccountController;
import fr.epsi.bank.bankapi.dto.Account;
import fr.epsi.bank.bankapi.repository.AccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountService {
    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    public List<Account> list() {
        return repository.findAll();
    }

    public Account findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte introuvable (id : " + id + " )"));
    }

    public Account create(AccountController.AccountRequest account) {
        return repository.save(new Account(repository.count() + 1, account.iban(), account.ownerName(), BigDecimal.ZERO));
    }

    public void delete(Long id) {
        if (findById(id) != null) {
            repository.deleteById(id);
        }
    }

    // Deposit and withdraw

    public Account deposit(Long id, AccountController.AmountRequest request) {
        Account account = findById(id);
        if (account != null) {
            account.setBalance(account.getBalance().add(request.amount()));
        }
        return account;
    }

    public Account withdraw(Long id, AccountController.AmountRequest request) {
        Account account = findById(id);
        if (account != null) {
            if (account.getBalance().subtract(request.amount()).compareTo(BigDecimal.ZERO) < 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Solde insuffisant : " + account.getBalance().doubleValue() + " € disponibles");
            }

            account.setBalance(account.getBalance().subtract(request.amount()));
        }
        return account;
    }

}
