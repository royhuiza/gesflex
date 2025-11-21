package com.example.proyecto.mappers;

import com.example.proyecto.dto.TiendaDTO;
import com.example.proyecto.entity.Tienda;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TiendaMapper extends BaseMappers<Tienda, TiendaDTO> {
}
