package com.example.proyecto.mappers;

import com.example.proyecto.dto.ChoferDTO;
import com.example.proyecto.entity.Chofer;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ChoferMapper extends BaseMappers<Chofer, ChoferDTO> {

    @Mapping(source = "persona.id", target = "personaId")
    ChoferDTO toDTO(Chofer chofer);

    @InheritInverseConfiguration
    Chofer toEntity(ChoferDTO choferDTO);
}
