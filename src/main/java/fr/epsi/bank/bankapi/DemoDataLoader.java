package fr.epsi.bank.bankapi;

import fr.epsi.bank.bankapi.dto.Account;
import fr.epsi.bank.bankapi.repository.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DemoDataLoader implements CommandLineRunner {
    public final AccountRepository repository;

    public DemoDataLoader(AccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (repository.findAll().isEmpty()) {
            repository.save(new Account(1L, "FR76-0001", "Alice Martin", BigDecimal.valueOf(1250.00)));
            repository.save(new Account(2L, "FR76-0002", "Bob Durand", BigDecimal.valueOf(80.00)));
            repository.save(new Account(3L, "FR76-0003", "Chloé Petit", BigDecimal.valueOf(1200.00)));
        }
    }
}
