package com.example.almacen.Usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record PeticionDeRegistroDTO(
        @NotNull
        String nombre,
        @NotNull
        String apellidos,
        @Email @NotNull
        String email,
        @NotNull
        String password
) {
}
