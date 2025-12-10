package com.example.almacen.Mueble;

import org.mapstruct.Mapper;

import java.util.Set;

@Mapper(componentModel = "spring")
public interface MuebleMapper {
    public MuebleDTO toDto(Mueble mueble);
    public Mueble toEntity(MuebleDTO muebleDTO);
    public Set<MuebleDTO> toDtoSet(Set<Mueble> muebles);
}
