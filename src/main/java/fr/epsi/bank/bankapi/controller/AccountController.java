package fr.epsi.bank.bankapi.controller;

import fr.epsi.bank.bankapi.model.Account;
import fr.epsi.bank.bankapi.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
class AccountController {

    private final AccountService service;
    ArrayList<Account> accounts = new ArrayList<>();

    AccountController(AccountService service) {
        this.service = service;
    }


    @GetMapping("/")
    public List<Account> accounts() {
        return service.list();
    }

    @GetMapping("/{id}")
    public Account accountById(@PathVariable long id) {
        return service.findById(id);
    }

    @PostMapping("")
    public ResponseEntity<Account> create(AccountService.AccountRequest request) {
        Account account = service.create(request);
        URI location = URI.create("/api/accounts/" + account.getId());
        return ResponseEntity.created(location).body(account);
    }

    @PutMapping("/{id}") // PUT /api/books/4
    public Account update(@PathVariable Long id,
                       @RequestBody AccountService.AccountRequest request) {
        Account account = service.findById(id);
        account.setIban(request.iban());
        account.setOwnerName(request.ownerName());
        return account; // 200 et le compte est modifié
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }

    public record MessageResponse(String... message) { }

}
