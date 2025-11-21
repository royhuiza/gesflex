package com.example.proyecto.mappers;

import com.example.proyecto.dto.SolicitudCargaDTO;
import com.example.proyecto.entity.SolicitudCarga;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SolicitudCargaMapper extends BaseMappers<SolicitudCarga, SolicitudCargaDTO> {

    @Mapping(source = "solicitud.id", target = "solicitudId")
    SolicitudCargaDTO toDTO(SolicitudCarga solicitudCarga);

    @InheritInverseConfiguration
    SolicitudCarga toEntity(SolicitudCargaDTO solicitudCargaDTO);
}
