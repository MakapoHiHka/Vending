package vendingsApi.api.Repository;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vendingsApi.api.Entity.User;
import vendingsApi.api.Enums.UserRole;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    List<User> findByRole(UserRole role);

    boolean existsByEmail(@NotBlank(message = "Email обязателен") @Email(message = "Некорректный email") String email);
}