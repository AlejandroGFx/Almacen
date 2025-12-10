package com.example.almacen.Producto;


import com.example.almacen.Mueble.Mueble;
import com.example.almacen.Mueble.MuebleDTO;
import org.mapstruct.Mapper;
import org.mapstruct.SubclassMapping;

import java.util.Set;

@Mapper(componentModel = "spring")
public interface ProductoMapper {
    public ProductoDTO toDto(Producto producto);
    public Producto toEntity(ProductoDTO productoDTO);
    public Set<ProductoDTO> toDtoSet(Set<Producto> productos);
}
