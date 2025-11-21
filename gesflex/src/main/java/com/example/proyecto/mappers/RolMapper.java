package com.example.proyecto.mappers;

import com.example.proyecto.dto.RolDTO;
import com.example.proyecto.entity.Rol;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RolMapper extends BaseMappers<Rol, RolDTO> {
}
