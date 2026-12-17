package fr.epsi.bank.bankapi.repository;

import fr.epsi.bank.bankapi.dto.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {

}
