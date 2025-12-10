package com.example.almacen.Juguete;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record JugueteDTO
    (Long id,
    @NotNull
    @NotBlank
    String nombre,
    @NotNull
    double precio,
    Long stock,
    @NotNull
    Long edadMinimaDeRestriccion){
}
