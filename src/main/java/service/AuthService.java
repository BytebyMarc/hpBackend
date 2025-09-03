package service;

import domain.User;
import repo.UserRepository;
import web.dto.LoginRequest;
import web.dto.RegisterRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;
    private final JwtService jwt;

    public AuthService(UserRepository users,
                       PasswordEncoder passwordEncoder,
                       AuthenticationManager authManager,
                       JwtService jwt) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
        this.authManager = authManager;
        this.jwt = jwt;
    }

    @Transactional
    public String register(RegisterRequest req) {
        String email = req.email().toLowerCase().trim();
        if (users.existsByEmail(email)) {
            throw new IllegalArgumentException("E-Mail bereits registriert");
        }
        var u = new User();
        u.setEmail(email);
        u.setPasswordHash(passwordEncoder.encode(req.password()));
        users.save(u);
        return jwt.createAccessToken(u);
    }

    public String login(LoginRequest req) {
        var authToken = new UsernamePasswordAuthenticationToken(
                req.email().toLowerCase().trim(), req.password());
        authManager.authenticate(authToken);
        var user = users.findByEmail(req.email().toLowerCase().trim()).orElseThrow();
        return jwt.createAccessToken(user);
    }
}
