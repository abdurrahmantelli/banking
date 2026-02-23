package tr.com.sisbank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tr.com.sisbank.model.BankAccount;
import java.util.Optional;

public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {
    Optional<BankAccount> findByAccountNumber(String accountNumber);
}
