package com.example.almacen.Mueble;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MuebleDTO(

        Long id,
        @NotNull
        @NotBlank
        String nombre,
        @NotNull
        double precio,
        long stock,
        @NotNull
        Long largo,
        @NotNull Long ancho,
        @NotNull Long altura
) {
}
