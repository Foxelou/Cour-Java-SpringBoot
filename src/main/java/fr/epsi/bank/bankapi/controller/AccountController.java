package fr.epsi.bank.bankapi.controller;

import fr.epsi.bank.bankapi.model.Account;
import fr.epsi.bank.bankapi.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/")
class AccountController {

    private final AccountService service;
    ArrayList<Account> accounts = new ArrayList<>();

    AccountController(AccountService service) {
        this.service = service;
    }


    @GetMapping("/api/accounts")
    public List<Account> accounts() {
        return service.list();
    }

    @GetMapping("/api/accounts/{id}")
    public Account accountById(@PathVariable long id) {
        return service.findByID(id);
    }

    @PostMapping("/api/accounts")
    public ResponseEntity<Account> create(AccountService.AccountRequest request) {
        Account account = service.create(request);
        URI location = URI.create("/api/accounts/" + account.getId());
        return ResponseEntity.created(location).body(account);
    }

    public record MessageResponse(String... message) { }

}
