package vendingsApi.api.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import vendingsApi.api.DTO.AuthResponse;
import vendingsApi.api.DTO.LoginRequest;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    public AuthResponse login(LoginRequest request) {
        // 1. Проверка логина/пароля через Spring Security
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        // 2. Загрузка данных пользователя для генерации токена
        var userDetails = userDetailsService.loadUserByUsername(request.email());

        // 3. Генерация JWT
        String token = jwtService.generateToken(userDetails);
        return new AuthResponse(token);
    }
}