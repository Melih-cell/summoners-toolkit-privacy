package com.myproject.summonerstoolkit.util

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import java.nio.charset.StandardCharsets
import java.util.Date
import javax.crypto.SecretKey

/**
 * Zhipu AI API için JWT token oluşturucu
 * API Key formatı: {id}.{secret}
 */
object JwtTokenGenerator {

    private const val TOKEN_EXPIRY_SECONDS = 3600 // 1 saat

    /**
     * Zhipu AI API key'inden JWT token oluşturur
     * @param apiKey Format: "id.secret"
     * @return JWT token string
     */
    fun generateToken(apiKey: String): String {
        val parts = apiKey.split(".")
        if (parts.size != 2) {
            throw IllegalArgumentException("Geçersiz API key formatı. Beklenen format: id.secret")
        }

        val id = parts[0]
        val secret = parts[1]

        val now = System.currentTimeMillis()
        val expMillis = now + TOKEN_EXPIRY_SECONDS * 1000

        // Secret key oluştur
        val secretKey: SecretKey = Keys.hmacShaKeyFor(secret.toByteArray(StandardCharsets.UTF_8))

        // JWT token oluştur
        return Jwts.builder()
            .header()
            .add("alg", "HS256")
            .add("sign_type", "SIGN")
            .and()
            .claim("api_key", id)
            .claim("exp", expMillis)
            .claim("timestamp", now)
            .signWith(secretKey, Jwts.SIG.HS256)
            .compact()
    }
}
