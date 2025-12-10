package com.example.almacen.Usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record PeticionDeLoginDTO(
        @Email
        String email,
        @NotNull
        String password
) {
}
