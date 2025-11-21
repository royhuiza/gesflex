package com.example.proyecto.mappers;

import com.example.proyecto.dto.PersonaDTO;
import com.example.proyecto.entity.Persona;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PersonaMapper extends BaseMappers<Persona, PersonaDTO> {
    // No hace falta @Mapping, los campos son directos
}

