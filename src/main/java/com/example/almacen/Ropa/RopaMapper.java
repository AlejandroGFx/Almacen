package com.example.almacen.Ropa;

import com.example.almacen.Producto.Producto;
import com.example.almacen.Producto.ProductoDTO;
import org.mapstruct.Mapper;

import java.util.Set;

@Mapper(componentModel = "spring")
public interface RopaMapper {

    public RopaDTO toRopaDTO(Ropa ropa);
    public Ropa toEntity(RopaDTO dto);
    public Set<RopaDTO> toDtoSet(Set<Ropa> productos);

}
