package vendingsApi.api.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vendingsApi.api.DTO.AuthResponse;
import vendingsApi.api.DTO.LoginRequest;
import vendingsApi.api.DTO.UserRequest;
import vendingsApi.api.DTO.UserResponse;
import vendingsApi.api.Entity.User;
import vendingsApi.api.Service.AuthService;
import vendingsApi.api.Service.UserService;

import java.util.logging.Logger;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserService userService;
    private static final Logger logger = Logger.getLogger(AuthController.class.getName());

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody UserRequest userRequest) {

        User user = new User();
        user.setEmail(userRequest.email());
        user.setFullName(userRequest.fullName());
        user.setRole(userRequest.role());
        user.setPhone(userRequest.phone());
        user.setPassword(userRequest.password());
        logger.info("User " + userRequest.email() + " signed up");
        return ResponseEntity.ok(userService.register(user));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        logger.info("User " + request.email() + " is logged in");
        return ResponseEntity.ok(authService.login(request));
    }

    @PutMapping("/{id}") public ResponseEntity<UserResponse> update(@PathVariable Long id, @Valid @RequestBody UserRequest dto) { return ResponseEntity.ok(userService.update(id, dto)); }
}