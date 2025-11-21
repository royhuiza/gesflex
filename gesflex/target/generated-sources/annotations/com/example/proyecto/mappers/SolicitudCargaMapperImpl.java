package com.example.proyecto.mappers;

import com.example.proyecto.dto.SolicitudCargaDTO;
import com.example.proyecto.entity.Solicitud;
import com.example.proyecto.entity.SolicitudCarga;
import java.math.BigDecimal;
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
public class SolicitudCargaMapperImpl implements SolicitudCargaMapper {

    @Override
    public List<SolicitudCargaDTO> toDTOs(List<SolicitudCarga> list) {
        if ( list == null ) {
            return null;
        }

        List<SolicitudCargaDTO> list1 = new ArrayList<SolicitudCargaDTO>( list.size() );
        for ( SolicitudCarga solicitudCarga : list ) {
            list1.add( toDTO( solicitudCarga ) );
        }

        return list1;
    }

    @Override
    public List<SolicitudCarga> toEntityList(List<SolicitudCargaDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<SolicitudCarga> list1 = new ArrayList<SolicitudCarga>( list.size() );
        for ( SolicitudCargaDTO solicitudCargaDTO : list ) {
            list1.add( toEntity( solicitudCargaDTO ) );
        }

        return list1;
    }

    @Override
    public SolicitudCargaDTO toDTO(SolicitudCarga solicitudCarga) {
        if ( solicitudCarga == null ) {
            return null;
        }

        SolicitudCargaDTO solicitudCargaDTO = new SolicitudCargaDTO();

        solicitudCargaDTO.setSolicitudId( solicitudCargaSolicitudId( solicitudCarga ) );
        solicitudCargaDTO.setDireccionTienda( solicitudCarga.getDireccionTienda() );
        if ( solicitudCarga.getCapacidad() != null ) {
            solicitudCargaDTO.setCapacidad( solicitudCarga.getCapacidad().doubleValue() );
        }
        solicitudCargaDTO.setVentanaInicio( solicitudCarga.getVentanaInicio() );
        solicitudCargaDTO.setVentanaFin( solicitudCarga.getVentanaFin() );
        solicitudCargaDTO.setFechaEntrega( solicitudCarga.getFechaEntrega() );
        solicitudCargaDTO.setDocumentosAdjuntos( solicitudCarga.getDocumentosAdjuntos() );

        return solicitudCargaDTO;
    }

    @Override
    public SolicitudCarga toEntity(SolicitudCargaDTO solicitudCargaDTO) {
        if ( solicitudCargaDTO == null ) {
            return null;
        }

        SolicitudCarga.SolicitudCargaBuilder solicitudCarga = SolicitudCarga.builder();

        solicitudCarga.solicitud( solicitudCargaDTOToSolicitud( solicitudCargaDTO ) );
        solicitudCarga.direccionTienda( solicitudCargaDTO.getDireccionTienda() );
        if ( solicitudCargaDTO.getCapacidad() != null ) {
            solicitudCarga.capacidad( BigDecimal.valueOf( solicitudCargaDTO.getCapacidad() ) );
        }
        solicitudCarga.ventanaInicio( solicitudCargaDTO.getVentanaInicio() );
        solicitudCarga.ventanaFin( solicitudCargaDTO.getVentanaFin() );
        solicitudCarga.fechaEntrega( solicitudCargaDTO.getFechaEntrega() );
        solicitudCarga.documentosAdjuntos( solicitudCargaDTO.getDocumentosAdjuntos() );

        return solicitudCarga.build();
    }

    private Long solicitudCargaSolicitudId(SolicitudCarga solicitudCarga) {
        Solicitud solicitud = solicitudCarga.getSolicitud();
        if ( solicitud == null ) {
            return null;
        }
        return solicitud.getId();
    }

    protected Solicitud solicitudCargaDTOToSolicitud(SolicitudCargaDTO solicitudCargaDTO) {
        if ( solicitudCargaDTO == null ) {
            return null;
        }

        Solicitud.SolicitudBuilder solicitud = Solicitud.builder();

        solicitud.id( solicitudCargaDTO.getSolicitudId() );

        return solicitud.build();
    }
}
