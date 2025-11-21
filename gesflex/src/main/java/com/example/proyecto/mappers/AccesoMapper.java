package com.example.proyecto.mappers;

import com.example.proyecto.dto.AccesoDTO;
import com.example.proyecto.entity.Acceso;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AccesoMapper extends BaseMappers<Acceso, AccesoDTO> {
}
