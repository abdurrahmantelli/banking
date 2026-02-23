package tr.com.sisbank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tr.com.sisbank.model.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
