package be.erobillard.amiral.bll.utils;

import be.erobillard.amiral.bll.models.auth.results.TokenContext;
import be.erobillard.amiral.dl.entities.User;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.function.Supplier;

@Component
public class JwtUtils {

    private final JwtParser jwtParser;
    private final Supplier<JwtBuilder> builderSupplier;

    private final long accessTokenValidity; // 15 minutes
    private final long refreshTokenValidity; // 7 days

    public JwtUtils(
            @Value("${env.jwt.secret}") String jwtSecret,
            @Value("${env.jwt.accessTokenValidity}") long accessTokenValidity,
            @Value("${env.jwt.refreshTokenValidity}") long refreshTokenValidity
    ) {
        this.accessTokenValidity = accessTokenValidity;
        this.refreshTokenValidity = refreshTokenValidity;

        SecretKey secretKey = Keys.hmacShaKeyFor(jwtSecret.getBytes());
        jwtParser = Jwts.parser().verifyWith(secretKey).build();
        this.builderSupplier = () -> Jwts.builder().signWith(secretKey);
    }

    public String generateAccessToken(User user) {
        return buildToken(user, accessTokenValidity);
    }

    public String generateRefreshToken(User user) {
        return buildToken(user, refreshTokenValidity);
    }

    private String buildToken(User user, long validitySeconds) {
        Date now = new Date();
        return builderSupplier.get()
                .subject(user.getUsername())
                .claim("id", user.getId())
                .claim("version", user.getTokenVersion())
                .issuedAt(now)
                .expiration(new Date(now.getTime() + validitySeconds * 1000))
                .compact();
    }

    public Claims parseClaims(String token) {
        return jwtParser.parseSignedClaims(token).getPayload();
    }

    private long getUserId(Claims claims) {
        return claims.get("id", Long.class);
    }

    private int getVersion(Claims claims) {
        return claims.get("version", Integer.class);
    }

    public TokenContext getContext(String token) {
        Claims claims = parseClaims(token);
        return new TokenContext(getUserId(claims), getVersion(claims));
    }

    public boolean validateToken(String token) {
        try {
            parseClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

}
