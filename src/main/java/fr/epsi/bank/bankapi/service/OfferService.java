package fr.epsi.bank.bankapi.service;

import fr.epsi.bank.bankapi.dto.Account;
import fr.epsi.bank.bankapi.dto.Offer;
import fr.epsi.bank.bankapi.repository.AccountRepository;
import fr.epsi.bank.bankapi.repository.OfferRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class OfferService {
    private final OfferRepository offerRepository;
    private final AccountService accountService;
    private final AccountRepository accountRepository;

    public OfferService(
            OfferRepository offerRepository,
            AccountService accountService,
            AccountRepository accountRepository) {
        this.offerRepository = offerRepository;
        this.accountService = accountService;
        this.accountRepository = accountRepository;
    }

    public List<Offer> list() {
        return offerRepository.findAll();
    }

    public Offer findById(Long id) {
        return offerRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Offre introuvable (id : " + id + " )")
        );
    }

    public List<Offer> accountListOffer(Long id) {
        return offerRepository.findByAccountsContaining(accountService.findById(id));
    }

    public Account subscribeOffer(Long id, Long offerId) {
        Account account = accountService.findById(id);
        Offer offer = findById(offerId);
        account.addOffer(offer);
        accountRepository.save(account);

        return account;
    }

    public void unsubscribeOffer(Long id, Long offerId) {
        Account account = accountService.findById(id);
        Offer offer = findById(offerId);
        account.removeOffer(offer);
        accountRepository.save(account);
    }
}
