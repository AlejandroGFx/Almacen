package com.example.almacen.Usuario;

public record RespuestaDeLogin(
        String token,
        Long expirationMs
) {
}
