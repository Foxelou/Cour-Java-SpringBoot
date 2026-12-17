package fr.epsi.bank.bankapi;

import fr.epsi.bank.bankapi.dto.Account;
import fr.epsi.bank.bankapi.dto.Operation;
import fr.epsi.bank.bankapi.dto.OperationType;
import fr.epsi.bank.bankapi.repository.AccountRepository;
import fr.epsi.bank.bankapi.repository.OperationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DemoDataLoader implements CommandLineRunner {
    public final AccountRepository accountRepository;
    public final OperationRepository operationRepository;

    public DemoDataLoader(AccountRepository accountRepository, OperationRepository operationRepository) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (accountRepository.findAll().isEmpty()) {
            Account alice = new Account(1L, "FR76-0001", "Alice Martin", BigDecimal.valueOf(1250.00));
            alice = accountRepository.save(alice);

            Operation operation = new Operation(OperationType.DEPOSIT, BigDecimal.valueOf(50), alice);
            operationRepository.save(operation);

            accountRepository.save(new Account(2L, "FR76-0002", "Bob Durand", BigDecimal.valueOf(80.00)));
            accountRepository.save(new Account(3L, "FR76-0003", "Chloé Petit", BigDecimal.valueOf(1200.00)));
        }
    }
}
