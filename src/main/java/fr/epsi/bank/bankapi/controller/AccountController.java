package fr.epsi.bank.bankapi.controller;

import fr.epsi.bank.bankapi.dto.Account;
import fr.epsi.bank.bankapi.service.AccountService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService service;

    AccountController(AccountService service) {
        this.service = service;
    }

    @GetMapping()
    public List<Account> accounts() {
        return service.list();
    }

    @GetMapping("/{id}")
    public Account accountById(@PathVariable long id) {
        return service.findById(id);
    }

    @PostMapping()
    public ResponseEntity<Account> create(@Valid AccountRequest request) {
        Account account = service.create(request);
        URI location = URI.create("/api/accounts/" + account.getId());
        return ResponseEntity.created(location).body(account);
    }

    @PutMapping("/{id}") // PUT /api/books/4
    public Account update(@PathVariable Long id, @Valid @RequestBody AccountRequest request) {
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

    public record AccountRequest(
            @NotBlank(message = "L'iban est obligatoire (iban)")
            String iban,
            @NotBlank(message = "Le nom est obligatoire (ownerName)")
            String ownerName
    ) { }

    // Deposit and withdraw

    @PostMapping("/{id}/deposit")
    public Account deposit(@PathVariable Long id, @RequestBody AmountRequest request) {
        return service.deposit(id, request);
    }

    @PostMapping("/{id}/withdraw")
    public Account withdraw(@PathVariable Long id, @RequestBody AmountRequest request) {
        return service.withdraw(id, request);
    }

    public record AmountRequest(
            @Positive(message = "Le montant doit etre positif et supérieur a zéro")
            @NotNull(message = "Un montant est obligatoire (amount)")
            BigDecimal amount
    ) { }
}
