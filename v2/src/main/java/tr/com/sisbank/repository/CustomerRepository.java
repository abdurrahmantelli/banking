package tr.com.sisbank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tr.com.sisbank.model.Customer;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByCustomerNo(String customerNo);
    Optional<Customer> findByUsername(String username);
}
