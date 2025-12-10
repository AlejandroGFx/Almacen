package com.example.almacen.Seguridad;

import com.example.almacen.Usuario.Usuario;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Base64;
import java.util.Date;

@Service
public class JwtService {
    private final String secretKey;
    private final Long expirationMs;

    public JwtService(@Value("${app.jwt.secret}") String secretKey, @Value("${app.jwt.expiration-ms}")
                      Long expirationMs) {
        this.secretKey = secretKey;
        this.expirationMs = expirationMs;
    }

    public String getSecretKey() {
        return secretKey;
    }

    public Long getExpirationMs() {
        return expirationMs;
    }

    public String generateToken(Usuario usuario) {
        try {
            Instant now = Instant.now();
            JWTClaimsSet claims = new JWTClaimsSet.Builder()
                    .subject(usuario.getNombre())
                    .issueTime(Date.from(now))
                    .expirationTime(Date.from(now.plusMillis(expirationMs)))
                    .claim("id", usuario.getId())
                    .claim("email", usuario.getEmail())
                    .claim("puesto", usuario.getPuesto())
                    .build();

            JWSHeader header = new JWSHeader(JWSAlgorithm.HS256);
            SignedJWT signedJWT = new SignedJWT(header, claims);

            byte[] secretBytes = Base64.getDecoder().decode(secretKey);
            JWSSigner signer = new MACSigner(secretBytes);

            signedJWT.sign(signer);
            return signedJWT.serialize();

        } catch (JOSEException e) {
            throw new RuntimeException("Error al generar JWT", e);
        }
    }
}
