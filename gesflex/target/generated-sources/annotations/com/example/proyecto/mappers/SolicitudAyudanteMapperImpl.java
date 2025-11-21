package com.example.proyecto.mappers;

import com.example.proyecto.dto.SolicitudAyudanteDTO;
import com.example.proyecto.entity.Ayudante;
import com.example.proyecto.entity.Solicitud;
import com.example.proyecto.entity.SolicitudAyudante;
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
public class SolicitudAyudanteMapperImpl implements SolicitudAyudanteMapper {

    @Override
    public List<SolicitudAyudanteDTO> toDTOs(List<SolicitudAyudante> list) {
        if ( list == null ) {
            return null;
        }

        List<SolicitudAyudanteDTO> list1 = new ArrayList<SolicitudAyudanteDTO>( list.size() );
        for ( SolicitudAyudante solicitudAyudante : list ) {
            list1.add( toDTO( solicitudAyudante ) );
        }

        return list1;
    }

    @Override
    public List<SolicitudAyudante> toEntityList(List<SolicitudAyudanteDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<SolicitudAyudante> list1 = new ArrayList<SolicitudAyudante>( list.size() );
        for ( SolicitudAyudanteDTO solicitudAyudanteDTO : list ) {
            list1.add( toEntity( solicitudAyudanteDTO ) );
        }

        return list1;
    }

    @Override
    public SolicitudAyudanteDTO toDTO(SolicitudAyudante solicitudAyudante) {
        if ( solicitudAyudante == null ) {
            return null;
        }

        SolicitudAyudanteDTO solicitudAyudanteDTO = new SolicitudAyudanteDTO();

        solicitudAyudanteDTO.setSolicitudId( solicitudAyudanteSolicitudId( solicitudAyudante ) );
        solicitudAyudanteDTO.setAyudanteId( solicitudAyudanteAyudanteId( solicitudAyudante ) );
        solicitudAyudanteDTO.setId( solicitudAyudante.getId() );

        return solicitudAyudanteDTO;
    }

    @Override
    public SolicitudAyudante toEntity(SolicitudAyudanteDTO solicitudAyudanteDTO) {
        if ( solicitudAyudanteDTO == null ) {
            return null;
        }

        SolicitudAyudante.SolicitudAyudanteBuilder solicitudAyudante = SolicitudAyudante.builder();

        solicitudAyudante.solicitud( solicitudAyudanteDTOToSolicitud( solicitudAyudanteDTO ) );
        solicitudAyudante.ayudante( solicitudAyudanteDTOToAyudante( solicitudAyudanteDTO ) );
        solicitudAyudante.id( solicitudAyudanteDTO.getId() );

        return solicitudAyudante.build();
    }

    private Long solicitudAyudanteSolicitudId(SolicitudAyudante solicitudAyudante) {
        Solicitud solicitud = solicitudAyudante.getSolicitud();
        if ( solicitud == null ) {
            return null;
        }
        return solicitud.getId();
    }

    private Long solicitudAyudanteAyudanteId(SolicitudAyudante solicitudAyudante) {
        Ayudante ayudante = solicitudAyudante.getAyudante();
        if ( ayudante == null ) {
            return null;
        }
        return ayudante.getId();
    }

    protected Solicitud solicitudAyudanteDTOToSolicitud(SolicitudAyudanteDTO solicitudAyudanteDTO) {
        if ( solicitudAyudanteDTO == null ) {
            return null;
        }

        Solicitud.SolicitudBuilder solicitud = Solicitud.builder();

        solicitud.id( solicitudAyudanteDTO.getSolicitudId() );

        return solicitud.build();
    }

    protected Ayudante solicitudAyudanteDTOToAyudante(SolicitudAyudanteDTO solicitudAyudanteDTO) {
        if ( solicitudAyudanteDTO == null ) {
            return null;
        }

        Ayudante.AyudanteBuilder ayudante = Ayudante.builder();

        ayudante.id( solicitudAyudanteDTO.getAyudanteId() );

        return ayudante.build();
    }
}
