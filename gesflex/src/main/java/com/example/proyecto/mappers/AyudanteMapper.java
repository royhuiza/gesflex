package com.example.proyecto.mappers;

import com.example.proyecto.dto.AyudanteDTO;
import com.example.proyecto.entity.Ayudante;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AyudanteMapper extends BaseMappers<Ayudante, AyudanteDTO> {

    @Mapping(source = "persona.id", target = "personaId")
    AyudanteDTO toDTO(Ayudante ayudante);

    @InheritInverseConfiguration
    Ayudante toEntity(AyudanteDTO ayudanteDTO);
}
