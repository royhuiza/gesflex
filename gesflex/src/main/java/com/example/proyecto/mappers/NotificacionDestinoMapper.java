package com.example.proyecto.mappers;

import com.example.proyecto.dto.NotificacionDestinoDTO;
import com.example.proyecto.entity.NotificacionDestino;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NotificacionDestinoMapper extends BaseMappers<NotificacionDestino, NotificacionDestinoDTO> {

    @Mapping(source = "notificacion.id", target = "notificacionId")
    @Mapping(source = "usuario.id", target = "usuarioId")
    @Mapping(source = "chofer.id", target = "choferId")
    @Mapping(source = "ayudante.id", target = "ayudanteId")
    NotificacionDestinoDTO toDTO(NotificacionDestino notificacionDestino);

    @InheritInverseConfiguration
    NotificacionDestino toEntity(NotificacionDestinoDTO notificacionDestinoDTO);
}
