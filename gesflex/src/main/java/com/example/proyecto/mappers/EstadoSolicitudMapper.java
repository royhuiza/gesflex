package com.example.proyecto.mappers;

import com.example.proyecto.dto.EstadoSolicitudDTO;
import com.example.proyecto.entity.EstadoSolicitud;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EstadoSolicitudMapper extends BaseMappers<EstadoSolicitud, EstadoSolicitudDTO> {
}
