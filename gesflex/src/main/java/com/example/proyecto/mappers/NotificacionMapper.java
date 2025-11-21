package com.example.proyecto.mappers;

import com.example.proyecto.dto.NotificacionDTO;
import com.example.proyecto.entity.Notificacion;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NotificacionMapper extends BaseMappers<Notificacion, NotificacionDTO> {

    @Mapping(source = "solicitud.id", target = "solicitudId")
    NotificacionDTO toDTO(Notificacion notificacion);

    @InheritInverseConfiguration
    Notificacion toEntity(NotificacionDTO notificacionDTO);
}
