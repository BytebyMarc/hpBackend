package web.dto;

public record TokenResponse(String accessToken, String tokenType, long expiresInSeconds) {
    public static TokenResponse bearer(String token, long expires) {
        return new TokenResponse(token, "Bearer", expires);
    }
}
