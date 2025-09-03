package web;

import repo.UserRepository;
import service.AuthService;
import service.JwtService;
import web.dto.LoginRequest;
import web.dto.RegisterRequest;
import web.dto.TokenResponse;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService auth;
    private final JwtService jwt;
    private final UserRepository users;

    public AuthController(AuthService auth, JwtService jwt, UserRepository users) {
        this.auth = auth;
        this.jwt = jwt;
        this.users = users;
    }

    @PostMapping("/register")
    public TokenResponse register(@Valid @RequestBody RegisterRequest req) {
        String token = auth.register(req);
        return TokenResponse.bearer(token, jwt.getExpiresInSeconds());
    }

    @PostMapping("/login")
    public TokenResponse login(@Valid @RequestBody LoginRequest req) {
        String token = auth.login(req);
        return TokenResponse.bearer(token, jwt.getExpiresInSeconds());
    }

    @GetMapping("/me")
    public Object me(@AuthenticationPrincipal Jwt jwt) {
        var userId = jwt.getSubject();
        var user = users.findById(java.util.UUID.fromString(userId)).orElseThrow();
        return java.util.Map.of(
                "id", user.getId(),
                "email", user.getEmail(),
                "emailVerified", user.isEmailVerified()
        );
    }
}
