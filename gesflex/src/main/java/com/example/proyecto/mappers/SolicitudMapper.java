package com.example.proyecto.mappers;

import com.example.proyecto.dto.SolicitudDTO;
import com.example.proyecto.entity.Solicitud;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SolicitudMapper extends BaseMappers<Solicitud, SolicitudDTO> {

    @Mapping(source = "empresa.id",          target = "empresaId")
    @Mapping(source = "almacen.id",          target = "almacenId")
    @Mapping(source = "usuarioCreacion.id",  target = "usuarioId")
    @Mapping(source = "estadoSolicitud.id",  target = "estadoSolicitudId")
    SolicitudDTO toDTO(Solicitud solicitud);

    @InheritInverseConfiguration
    Solicitud toEntity(SolicitudDTO solicitudDTO);
}
