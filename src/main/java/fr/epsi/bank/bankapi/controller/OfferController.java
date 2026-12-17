package fr.epsi.bank.bankapi.controller;

import fr.epsi.bank.bankapi.dto.Offer;
import fr.epsi.bank.bankapi.service.OfferService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/offers")
public class OfferController {

    private final OfferService offerService;

    OfferController(OfferService offerService) {
        this.offerService = offerService;
    }

    @GetMapping()
    public List<Offer> offers() {
        return offerService.list();
    }

    @GetMapping("/{id}")
    public Offer offerById(@PathVariable long id) {
        return offerService.findById(id);
    }

    /*@PostMapping()
    public ResponseEntity<Account> create(@Valid AccountRequest request) {
        Account account = accountService.create(request);
        URI location = URI.create("/api/accounts/" + account.getId());
        return ResponseEntity.created(location).body(account);
    }

    @PutMapping("/{id}") // PUT /api/books/4
    public Account update(@PathVariable Long id, @Valid @RequestBody AccountRequest request) {
        Account account = accountService.findById(id);
        account.setIban(request.iban());
        account.setOwnerName(request.ownerName());
        return account; // 200 et le compte est modifié
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        accountService.delete(id);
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
    public Account deposit(@PathVariable Long id, @Valid @RequestBody AmountRequest request) {
        return operationService.deposit(id, request);
    }

    @PostMapping("/{id}/withdraw")
    public Account withdraw(@PathVariable Long id, @Valid @RequestBody AmountRequest request) {
        return operationService.withdraw(id, request);
    }

    @GetMapping("{id}/operations")
    public List<Operation> operations(@PathVariable Long id) {
        return operationService.operations(id);
    }

    public record AmountRequest(
            @Positive(message = "Le montant doit etre positif et supérieur a zéro")
            @NotNull(message = "Un montant est obligatoire (amount)")
            BigDecimal amount
    ) { }*/
}
