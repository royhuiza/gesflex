package com.example.proyecto.mappers;

import com.example.proyecto.dto.SolicitudAyudanteDTO;
import com.example.proyecto.entity.SolicitudAyudante;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SolicitudAyudanteMapper extends BaseMappers<SolicitudAyudante, SolicitudAyudanteDTO> {

    @Mapping(source = "solicitud.id", target = "solicitudId")
    @Mapping(source = "ayudante.id", target = "ayudanteId")
    SolicitudAyudanteDTO toDTO(SolicitudAyudante solicitudAyudante);

    @InheritInverseConfiguration
    SolicitudAyudante toEntity(SolicitudAyudanteDTO solicitudAyudanteDTO);
}
