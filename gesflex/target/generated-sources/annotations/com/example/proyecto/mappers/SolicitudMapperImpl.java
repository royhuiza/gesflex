package com.example.proyecto.mappers;

import com.example.proyecto.dto.SolicitudDTO;
import com.example.proyecto.entity.Almacen;
import com.example.proyecto.entity.Empresa;
import com.example.proyecto.entity.EstadoSolicitud;
import com.example.proyecto.entity.Solicitud;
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
public class SolicitudMapperImpl implements SolicitudMapper {

    @Override
    public List<SolicitudDTO> toDTOs(List<Solicitud> list) {
        if ( list == null ) {
            return null;
        }

        List<SolicitudDTO> list1 = new ArrayList<SolicitudDTO>( list.size() );
        for ( Solicitud solicitud : list ) {
            list1.add( toDTO( solicitud ) );
        }

        return list1;
    }

    @Override
    public List<Solicitud> toEntityList(List<SolicitudDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Solicitud> list1 = new ArrayList<Solicitud>( list.size() );
        for ( SolicitudDTO solicitudDTO : list ) {
            list1.add( toEntity( solicitudDTO ) );
        }

        return list1;
    }

    @Override
    public SolicitudDTO toDTO(Solicitud solicitud) {
        if ( solicitud == null ) {
            return null;
        }

        SolicitudDTO solicitudDTO = new SolicitudDTO();

        solicitudDTO.setEmpresaId( solicitudEmpresaId( solicitud ) );
        solicitudDTO.setAlmacenId( solicitudAlmacenId( solicitud ) );
        solicitudDTO.setUsuarioId( solicitudUsuarioCreacionId( solicitud ) );
        solicitudDTO.setEstadoSolicitudId( solicitudEstadoSolicitudId( solicitud ) );
        solicitudDTO.setId( solicitud.getId() );
        solicitudDTO.setCodigoSolicitud( solicitud.getCodigoSolicitud() );
        solicitudDTO.setFechaSolicitud( solicitud.getFechaSolicitud() );
        solicitudDTO.setObservaciones( solicitud.getObservaciones() );

        return solicitudDTO;
    }

    @Override
    public Solicitud toEntity(SolicitudDTO solicitudDTO) {
        if ( solicitudDTO == null ) {
            return null;
        }

        Solicitud.SolicitudBuilder solicitud = Solicitud.builder();

        solicitud.empresa( solicitudDTOToEmpresa( solicitudDTO ) );
        solicitud.almacen( solicitudDTOToAlmacen( solicitudDTO ) );
        solicitud.usuarioCreacion( solicitudDTOToUsuario( solicitudDTO ) );
        solicitud.estadoSolicitud( solicitudDTOToEstadoSolicitud( solicitudDTO ) );
        solicitud.id( solicitudDTO.getId() );
        solicitud.codigoSolicitud( solicitudDTO.getCodigoSolicitud() );
        solicitud.fechaSolicitud( solicitudDTO.getFechaSolicitud() );
        solicitud.observaciones( solicitudDTO.getObservaciones() );

        return solicitud.build();
    }

    private Long solicitudEmpresaId(Solicitud solicitud) {
        Empresa empresa = solicitud.getEmpresa();
        if ( empresa == null ) {
            return null;
        }
        return empresa.getId();
    }

    private Long solicitudAlmacenId(Solicitud solicitud) {
        Almacen almacen = solicitud.getAlmacen();
        if ( almacen == null ) {
            return null;
        }
        return almacen.getId();
    }

    private Long solicitudUsuarioCreacionId(Solicitud solicitud) {
        Usuario usuarioCreacion = solicitud.getUsuarioCreacion();
        if ( usuarioCreacion == null ) {
            return null;
        }
        return usuarioCreacion.getId();
    }

    private Long solicitudEstadoSolicitudId(Solicitud solicitud) {
        EstadoSolicitud estadoSolicitud = solicitud.getEstadoSolicitud();
        if ( estadoSolicitud == null ) {
            return null;
        }
        return estadoSolicitud.getId();
    }

    protected Empresa solicitudDTOToEmpresa(SolicitudDTO solicitudDTO) {
        if ( solicitudDTO == null ) {
            return null;
        }

        Empresa.EmpresaBuilder empresa = Empresa.builder();

        empresa.id( solicitudDTO.getEmpresaId() );

        return empresa.build();
    }

    protected Almacen solicitudDTOToAlmacen(SolicitudDTO solicitudDTO) {
        if ( solicitudDTO == null ) {
            return null;
        }

        Almacen.AlmacenBuilder almacen = Almacen.builder();

        almacen.id( solicitudDTO.getAlmacenId() );

        return almacen.build();
    }

    protected Usuario solicitudDTOToUsuario(SolicitudDTO solicitudDTO) {
        if ( solicitudDTO == null ) {
            return null;
        }

        Usuario.UsuarioBuilder usuario = Usuario.builder();

        usuario.id( solicitudDTO.getUsuarioId() );

        return usuario.build();
    }

    protected EstadoSolicitud solicitudDTOToEstadoSolicitud(SolicitudDTO solicitudDTO) {
        if ( solicitudDTO == null ) {
            return null;
        }

        EstadoSolicitud.EstadoSolicitudBuilder estadoSolicitud = EstadoSolicitud.builder();

        estadoSolicitud.id( solicitudDTO.getEstadoSolicitudId() );

        return estadoSolicitud.build();
    }
}
