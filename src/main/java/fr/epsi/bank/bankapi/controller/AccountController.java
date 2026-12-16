package fr.epsi.bank.bankapi.controller;

import fr.epsi.bank.bankapi.model.Account;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/")
class AccountController {

    ArrayList<Account> accounts = new ArrayList<>();

    AccountController() {
        this.accounts.add(new Account(1, "FR76-0001", "Jake", BigDecimal.valueOf(100)));
        this.accounts.add(new Account(2, "FR76-0002", "John", BigDecimal.valueOf(150)));
        this.accounts.add(new Account(3, "FR76-0003", "Jane", BigDecimal.valueOf(90)));

    }


    @GetMapping("/api/accounts")
    public List<Account> accounts() {
        return this.accounts;
    }

    @GetMapping("/api/accounts/{id}")
    public Account accountById(@PathVariable long id) {
        return accounts.stream().filter(account -> account.getId() == id).findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Compte introuvable (id :" + id + ")"
                ));
    }

    public record MessageResponse(String... message) { }

}
