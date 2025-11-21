package com.example.proyecto.mappers;

import com.example.proyecto.dto.NotificacionDestinoDTO;
import com.example.proyecto.entity.Ayudante;
import com.example.proyecto.entity.Chofer;
import com.example.proyecto.entity.Notificacion;
import com.example.proyecto.entity.NotificacionDestino;
import com.example.proyecto.entity.Usuario;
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
public class NotificacionDestinoMapperImpl implements NotificacionDestinoMapper {

    @Override
    public List<NotificacionDestinoDTO> toDTOs(List<NotificacionDestino> list) {
        if ( list == null ) {
            return null;
        }

        List<NotificacionDestinoDTO> list1 = new ArrayList<NotificacionDestinoDTO>( list.size() );
        for ( NotificacionDestino notificacionDestino : list ) {
            list1.add( toDTO( notificacionDestino ) );
        }

        return list1;
    }

    @Override
    public List<NotificacionDestino> toEntityList(List<NotificacionDestinoDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<NotificacionDestino> list1 = new ArrayList<NotificacionDestino>( list.size() );
        for ( NotificacionDestinoDTO notificacionDestinoDTO : list ) {
            list1.add( toEntity( notificacionDestinoDTO ) );
        }

        return list1;
    }

    @Override
    public NotificacionDestinoDTO toDTO(NotificacionDestino notificacionDestino) {
        if ( notificacionDestino == null ) {
            return null;
        }

        NotificacionDestinoDTO notificacionDestinoDTO = new NotificacionDestinoDTO();

        notificacionDestinoDTO.setNotificacionId( notificacionDestinoNotificacionId( notificacionDestino ) );
        notificacionDestinoDTO.setUsuarioId( notificacionDestinoUsuarioId( notificacionDestino ) );
        notificacionDestinoDTO.setChoferId( notificacionDestinoChoferId( notificacionDestino ) );
        notificacionDestinoDTO.setAyudanteId( notificacionDestinoAyudanteId( notificacionDestino ) );
        notificacionDestinoDTO.setId( notificacionDestino.getId() );
        notificacionDestinoDTO.setEstadoLectura( notificacionDestino.getEstadoLectura() );
        notificacionDestinoDTO.setFechaLectura( notificacionDestino.getFechaLectura() );

        return notificacionDestinoDTO;
    }

    @Override
    public NotificacionDestino toEntity(NotificacionDestinoDTO notificacionDestinoDTO) {
        if ( notificacionDestinoDTO == null ) {
            return null;
        }

        NotificacionDestino.NotificacionDestinoBuilder notificacionDestino = NotificacionDestino.builder();

        notificacionDestino.notificacion( notificacionDestinoDTOToNotificacion( notificacionDestinoDTO ) );
        notificacionDestino.usuario( notificacionDestinoDTOToUsuario( notificacionDestinoDTO ) );
        notificacionDestino.chofer( notificacionDestinoDTOToChofer( notificacionDestinoDTO ) );
        notificacionDestino.ayudante( notificacionDestinoDTOToAyudante( notificacionDestinoDTO ) );
        notificacionDestino.id( notificacionDestinoDTO.getId() );
        notificacionDestino.estadoLectura( notificacionDestinoDTO.getEstadoLectura() );
        notificacionDestino.fechaLectura( notificacionDestinoDTO.getFechaLectura() );

        return notificacionDestino.build();
    }

    private Long notificacionDestinoNotificacionId(NotificacionDestino notificacionDestino) {
        Notificacion notificacion = notificacionDestino.getNotificacion();
        if ( notificacion == null ) {
            return null;
        }
        return notificacion.getId();
    }

    private Long notificacionDestinoUsuarioId(NotificacionDestino notificacionDestino) {
        Usuario usuario = notificacionDestino.getUsuario();
        if ( usuario == null ) {
            return null;
        }
        return usuario.getId();
    }

    private Long notificacionDestinoChoferId(NotificacionDestino notificacionDestino) {
        Chofer chofer = notificacionDestino.getChofer();
        if ( chofer == null ) {
            return null;
        }
        return chofer.getId();
    }

    private Long notificacionDestinoAyudanteId(NotificacionDestino notificacionDestino) {
        Ayudante ayudante = notificacionDestino.getAyudante();
        if ( ayudante == null ) {
            return null;
        }
        return ayudante.getId();
    }

    protected Notificacion notificacionDestinoDTOToNotificacion(NotificacionDestinoDTO notificacionDestinoDTO) {
        if ( notificacionDestinoDTO == null ) {
            return null;
        }

        Notificacion.NotificacionBuilder notificacion = Notificacion.builder();

        notificacion.id( notificacionDestinoDTO.getNotificacionId() );

        return notificacion.build();
    }

    protected Usuario notificacionDestinoDTOToUsuario(NotificacionDestinoDTO notificacionDestinoDTO) {
        if ( notificacionDestinoDTO == null ) {
            return null;
        }

        Usuario.UsuarioBuilder usuario = Usuario.builder();

        usuario.id( notificacionDestinoDTO.getUsuarioId() );

        return usuario.build();
    }

    protected Chofer notificacionDestinoDTOToChofer(NotificacionDestinoDTO notificacionDestinoDTO) {
        if ( notificacionDestinoDTO == null ) {
            return null;
        }

        Chofer.ChoferBuilder chofer = Chofer.builder();

        chofer.id( notificacionDestinoDTO.getChoferId() );

        return chofer.build();
    }

    protected Ayudante notificacionDestinoDTOToAyudante(NotificacionDestinoDTO notificacionDestinoDTO) {
        if ( notificacionDestinoDTO == null ) {
            return null;
        }

        Ayudante.AyudanteBuilder ayudante = Ayudante.builder();

        ayudante.id( notificacionDestinoDTO.getAyudanteId() );

        return ayudante.build();
    }
}
