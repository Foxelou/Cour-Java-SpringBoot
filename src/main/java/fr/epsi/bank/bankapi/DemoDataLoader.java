package fr.epsi.bank.bankapi;

import fr.epsi.bank.bankapi.dto.Account;
import fr.epsi.bank.bankapi.dto.Offer;
import fr.epsi.bank.bankapi.dto.Operation;
import fr.epsi.bank.bankapi.dto.OperationType;
import fr.epsi.bank.bankapi.repository.AccountRepository;
import fr.epsi.bank.bankapi.repository.OfferRepository;
import fr.epsi.bank.bankapi.repository.OperationRepository;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

@Component
public class DemoDataLoader implements CommandLineRunner {
    public final AccountRepository accountRepository;
    public final OperationRepository operationRepository;
    public final OfferRepository offerRepository;

    public DemoDataLoader(AccountRepository accountRepository,
                          OperationRepository operationRepository,
                          OfferRepository offerRepository) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
        this.offerRepository = offerRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (accountRepository.findAll().isEmpty()) {
            Account alice = new Account(1L, "FR76-0001", "Alice Martin", BigDecimal.valueOf(1250.00));
            alice = accountRepository.save(alice);

            Operation operation = new Operation(OperationType.DEPOSIT, BigDecimal.valueOf(50), alice);
            operationRepository.save(operation);

            accountRepository.save(new Account(2L, "FR76-0002", "Bob Durand", BigDecimal.valueOf(80.00)));
            accountRepository.save(new Account(3L, "FR76-0003", "Chloé Petit", BigDecimal.valueOf(1200.00)));
        }
        if (offerRepository.findAll().isEmpty()) {
            Offer card = new Offer("CARD", "Carte Visa", BigDecimal.valueOf(2.00));
            Offer insurance = new Offer("INSURANCE", "Assurance moyens de paiement", BigDecimal.valueOf(1.50));

            offerRepository.save(card);
            offerRepository.save(insurance);
            offerRepository.save(new Offer("SMS", "Alertes SMS", BigDecimal.valueOf(0.90)));

            Optional<Account> account = accountRepository.findById(1L);
            if (account.isPresent()) {
                System.out.println();
                account.get().addOffer(card);
                account.get().addOffer(insurance);
                accountRepository.save(account.get());
            }
        }
    }
}
