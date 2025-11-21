package com.example.proyecto.mappers;

import com.example.proyecto.dto.NotificacionDTO;
import com.example.proyecto.entity.Notificacion;
import com.example.proyecto.entity.Solicitud;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-20T16:17:04-0500",
    comments = "version: 1.6.0, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class NotificacionMapperImpl implements NotificacionMapper {

    @Override
    public List<NotificacionDTO> toDTOs(List<Notificacion> list) {
        if ( list == null ) {
            return null;
        }

        List<NotificacionDTO> list1 = new ArrayList<NotificacionDTO>( list.size() );
        for ( Notificacion notificacion : list ) {
            list1.add( toDTO( notificacion ) );
        }

        return list1;
    }

    @Override
    public List<Notificacion> toEntityList(List<NotificacionDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Notificacion> list1 = new ArrayList<Notificacion>( list.size() );
        for ( NotificacionDTO notificacionDTO : list ) {
            list1.add( toEntity( notificacionDTO ) );
        }

        return list1;
    }

    @Override
    public NotificacionDTO toDTO(Notificacion notificacion) {
        if ( notificacion == null ) {
            return null;
        }

        NotificacionDTO notificacionDTO = new NotificacionDTO();

        notificacionDTO.setSolicitudId( notificacionSolicitudId( notificacion ) );
        notificacionDTO.setId( notificacion.getId() );
        notificacionDTO.setFechaEnvio( notificacion.getFechaEnvio() );
        notificacionDTO.setMensaje( notificacion.getMensaje() );
        notificacionDTO.setTipoDestino( notificacion.getTipoDestino() );

        return notificacionDTO;
    }

    @Override
    public Notificacion toEntity(NotificacionDTO notificacionDTO) {
        if ( notificacionDTO == null ) {
            return null;
        }

        Notificacion.NotificacionBuilder notificacion = Notificacion.builder();

        notificacion.solicitud( notificacionDTOToSolicitud( notificacionDTO ) );
        notificacion.id( notificacionDTO.getId() );
        notificacion.fechaEnvio( notificacionDTO.getFechaEnvio() );
        notificacion.mensaje( notificacionDTO.getMensaje() );
        notificacion.tipoDestino( notificacionDTO.getTipoDestino() );

        return notificacion.build();
    }

    private Long notificacionSolicitudId(Notificacion notificacion) {
        Solicitud solicitud = notificacion.getSolicitud();
        if ( solicitud == null ) {
            return null;
        }
        return solicitud.getId();
    }

    protected Solicitud notificacionDTOToSolicitud(NotificacionDTO notificacionDTO) {
        if ( notificacionDTO == null ) {
            return null;
        }

        Solicitud.SolicitudBuilder solicitud = Solicitud.builder();

        solicitud.id( notificacionDTO.getSolicitudId() );

        return solicitud.build();
    }
}
