package service;

import domain.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.Duration;

@Service
public class JwtService {
    private final JwtEncoder encoder;
    private final Duration ttl;

    public JwtService(JwtEncoder encoder, @Value("${jwt.ttl}") Duration ttl) {
        this.encoder = encoder;
        this.ttl = ttl;
    }

    public String createAccessToken(User user) {
        Instant now = Instant.now();
        var claims = JwtClaimsSet.builder()
                .issuer("hppsy-auth")
                .issuedAt(now)
                .expiresAt(now.plus(ttl))
                .subject(user.getId().toString())
                .claim("email", user.getEmail())
                .claim("scope", "user")
                .build();

        var headers = JwsHeader.with(() -> "HS256").build();
        return this.encoder.encode(JwtEncoderParameters.from(headers, claims)).getTokenValue();
    }

    public long getExpiresInSeconds() { return ttl.toSeconds(); }
}
