package vendingsApi.api.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vendingsApi.api.DTO.UserRequest;
import vendingsApi.api.DTO.UserResponse;
import vendingsApi.api.Entity.User;
import vendingsApi.api.Repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public List<User> getAll() { return repository.findAll(); }

    public User getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Пользователь не найден"));
    }

    public User getByEmail(String email) {
        return repository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Пользователь не найден"));
    }

    @Transactional
    public User register(User user) {
        if (repository.findByEmail(user.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email уже зарегистрирован");
        }
        // Хешируем пароль ДО сохранения в БД
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repository.save(user);
    }
    public List<UserResponse> findAll() { return repository.findAll().stream().map(this::toResponse).collect(Collectors.toList()); }
    public UserResponse findById(Long id) {
        return toResponse(repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Пользователь не найден")));
    }

    @Transactional
    public UserResponse update(Long id, UserRequest req) {
        User entity = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Пользователь не найден"));
        entity.setFullName(req.fullName()); entity.setEmail(req.email()); entity.setPhone(req.phone()); entity.setRole(req.role());
        if (req.password() != null && !req.password().isBlank()) {
            entity.setPassword(passwordEncoder.encode(req.password()));
        }
        return toResponse(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new IllegalArgumentException("Пользователь не найден для удаления");
        repository.deleteById(id);
    }

    private UserResponse toResponse(User e) {
        return new UserResponse(e.getId(), e.getFullName(), e.getEmail(), e.getPhone(), e.getRole());
    }
}
