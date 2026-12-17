package fr.epsi.bank.bankapi.repository;

import fr.epsi.bank.bankapi.dto.Account;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.*;

@Repository
@Deprecated(forRemoval = true)
public class InMemoryAccountRepository {
    private final Map<Long, Account> accounts = new LinkedHashMap<>();

    InMemoryAccountRepository() {
        this.accounts.put(1L, new Account(1L, "FR76-0001", "Jake", BigDecimal.valueOf(100)));
        this.accounts.put(2L, new Account(2L, "FR76-0002", "John", BigDecimal.valueOf(150)));
        this.accounts.put(3L, new Account(3L, "FR76-0003", "Jane", BigDecimal.valueOf(90)));
    }

    public List<Account> findAll() {
        return new ArrayList<>(accounts.values());
    }

    public Optional<Account> findById(Long id) {
        return Optional.ofNullable(accounts.get(id));
    }

    public Account save(Account account) {
        if (account.getId() == null) {
            account.setId(getNextInt());
        }
        accounts.put(account.getId(), account);
        return account;
    }

    public void delete(Long id) {
        accounts.remove(id);
    }

    public Long getNextInt() {
        return (long) (accounts.size() + 1);
    }
}
