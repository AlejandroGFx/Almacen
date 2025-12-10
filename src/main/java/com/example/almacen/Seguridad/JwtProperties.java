package com.example.almacen.Seguridad;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.jwt")
class JwtProperties {
    String secretKey;
    Long expiration;
}
