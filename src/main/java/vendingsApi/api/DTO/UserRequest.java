package vendingsApi.api.DTO;

import jakarta.validation.constraints.*;
import vendingsApi.api.Enums.UserRole;

public record UserRequest(
        @NotBlank(message = "ФИО обязательно") String fullName,
        @NotBlank(message = "Email обязателен") @Email(message = "Некорректный email") String email,
        @NotBlank(message = "Телефон обязателен") @Pattern(regexp = "^\\+?[\\d\\s\\-()]{7,15}$", message = "Некорректный телефон") String phone,
        @NotNull(message = "Роль обязательна") UserRole role,
        @NotBlank(message = "Пароль обязателен") @Size(min = 6, message = "Пароль должен быть не менее 6 символов") String password
) {}