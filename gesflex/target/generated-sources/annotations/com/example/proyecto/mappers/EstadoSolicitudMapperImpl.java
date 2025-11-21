package com.example.proyecto.mappers;

import com.example.proyecto.dto.EstadoSolicitudDTO;
import com.example.proyecto.entity.EstadoSolicitud;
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
public class EstadoSolicitudMapperImpl implements EstadoSolicitudMapper {

    @Override
    public EstadoSolicitudDTO toDTO(EstadoSolicitud entity) {
        if ( entity == null ) {
            return null;
        }

        EstadoSolicitudDTO estadoSolicitudDTO = new EstadoSolicitudDTO();

        estadoSolicitudDTO.setId( entity.getId() );
        estadoSolicitudDTO.setCodigo( entity.getCodigo() );
        estadoSolicitudDTO.setDescripcion( entity.getDescripcion() );

        return estadoSolicitudDTO;
    }

    @Override
    public EstadoSolicitud toEntity(EstadoSolicitudDTO dto) {
        if ( dto == null ) {
            return null;
        }

        EstadoSolicitud.EstadoSolicitudBuilder estadoSolicitud = EstadoSolicitud.builder();

        estadoSolicitud.id( dto.getId() );
        estadoSolicitud.codigo( dto.getCodigo() );
        estadoSolicitud.descripcion( dto.getDescripcion() );

        return estadoSolicitud.build();
    }

    @Override
    public List<EstadoSolicitudDTO> toDTOs(List<EstadoSolicitud> list) {
        if ( list == null ) {
            return null;
        }

        List<EstadoSolicitudDTO> list1 = new ArrayList<EstadoSolicitudDTO>( list.size() );
        for ( EstadoSolicitud estadoSolicitud : list ) {
            list1.add( toDTO( estadoSolicitud ) );
        }

        return list1;
    }

    @Override
    public List<EstadoSolicitud> toEntityList(List<EstadoSolicitudDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<EstadoSolicitud> list1 = new ArrayList<EstadoSolicitud>( list.size() );
        for ( EstadoSolicitudDTO estadoSolicitudDTO : list ) {
            list1.add( toEntity( estadoSolicitudDTO ) );
        }

        return list1;
    }
}
