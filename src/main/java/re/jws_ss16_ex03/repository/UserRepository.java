package re.jws_ss16_ex03.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.jws_ss16_ex03.entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
