package fr.epsi.bank.bankapi.service;

import fr.epsi.bank.bankapi.model.Account;
import fr.epsi.bank.bankapi.repository.InMemoryAccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountService {
    private final InMemoryAccountRepository repository;

    public AccountService(InMemoryAccountRepository repository) {
        this.repository = repository;
    }

    public List<Account> list() {
        return repository.findAll();
    }

    public Account findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Compte introuvable (id : " + id + " )"));
    }

    public record AccountRequest(String iban, String ownerName) {

    }

    public Account create(AccountRequest account) {
        return repository.save(new Account(repository.getNextInt(), account.iban(), account.ownerName(), BigDecimal.ZERO));
    }

    public void delete(Long id) {
        if (findById(id) != null) {
            repository.delete(id);
        }
    }

}
