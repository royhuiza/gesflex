package com.example.proyecto.mappers;

import com.example.proyecto.dto.AlmacenDTO;
import com.example.proyecto.entity.Almacen;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AlmacenMapper extends BaseMappers<Almacen, AlmacenDTO> {

    @Mapping(source = "empresa.id", target = "empresaId")
    AlmacenDTO toDTO(Almacen almacen);

    @InheritInverseConfiguration
    Almacen toEntity(AlmacenDTO almacenDTO);
}
