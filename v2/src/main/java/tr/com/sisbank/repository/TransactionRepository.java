package tr.com.sisbank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tr.com.sisbank.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
