package vendingsApi.api.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vendingsApi.api.Enums.UserRole;

@Getter(AccessLevel.PUBLIC)
@Setter(AccessLevel.PUBLIC)
@Entity
@Table(name = "users")
@NoArgsConstructor
public class User {
    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 1.ah ФИО */
    @Column(nullable = false)
    @NotBlank(message = "ФИО пользователя обязательно")
    private String fullName;

    /** 1.ai Email */
    @Column(nullable = false, unique = true)
    @Email(message = "Некорректный формат email")
    @NotBlank(message = "Email обязателен")
    private String email;

    /** 1.ai Телефон */
    @Column(nullable = false)
    @Pattern(regexp = "^\\+?[\\d\\s\\-()]{7,15}$", message = "Некорректный формат телефона")
    @NotBlank(message = "Телефон обязателен")
    private String phone;

    /** 1.aj Роль */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull(message = "Роль пользователя обязательна")
    private UserRole role;

    @JsonIgnore
    @Column(nullable = false)
    private String password;
}
