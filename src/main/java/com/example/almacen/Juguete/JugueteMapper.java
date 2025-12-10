package com.example.almacen.Juguete;

import org.mapstruct.Mapper;

import java.util.Set;

@Mapper(componentModel = "spring")
public interface JugueteMapper {
    public JugueteDTO toDto(Juguete juguete);
    public Juguete toEntity(JugueteDTO jugueteDTO);
    public Set<JugueteDTO> toDtoSet(Set<Juguete> juguetes);
}
