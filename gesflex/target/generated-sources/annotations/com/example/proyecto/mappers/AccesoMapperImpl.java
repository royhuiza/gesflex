package com.example.proyecto.mappers;

import com.example.proyecto.dto.AccesoDTO;
import com.example.proyecto.entity.Acceso;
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
public class AccesoMapperImpl implements AccesoMapper {

    @Override
    public AccesoDTO toDTO(Acceso entity) {
        if ( entity == null ) {
            return null;
        }

        AccesoDTO accesoDTO = new AccesoDTO();

        accesoDTO.setId( entity.getId() );
        accesoDTO.setNombreAcceso( entity.getNombreAcceso() );

        return accesoDTO;
    }

    @Override
    public Acceso toEntity(AccesoDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Acceso.AccesoBuilder acceso = Acceso.builder();

        acceso.id( dto.getId() );
        acceso.nombreAcceso( dto.getNombreAcceso() );

        return acceso.build();
    }

    @Override
    public List<AccesoDTO> toDTOs(List<Acceso> list) {
        if ( list == null ) {
            return null;
        }

        List<AccesoDTO> list1 = new ArrayList<AccesoDTO>( list.size() );
        for ( Acceso acceso : list ) {
            list1.add( toDTO( acceso ) );
        }

        return list1;
    }

    @Override
    public List<Acceso> toEntityList(List<AccesoDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Acceso> list1 = new ArrayList<Acceso>( list.size() );
        for ( AccesoDTO accesoDTO : list ) {
            list1.add( toEntity( accesoDTO ) );
        }

        return list1;
    }
}
