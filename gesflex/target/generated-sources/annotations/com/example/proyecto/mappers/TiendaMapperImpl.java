package com.example.proyecto.mappers;

import com.example.proyecto.dto.TiendaDTO;
import com.example.proyecto.entity.Tienda;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-20T16:17:03-0500",
    comments = "version: 1.6.0, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class TiendaMapperImpl implements TiendaMapper {

    @Override
    public TiendaDTO toDTO(Tienda entity) {
        if ( entity == null ) {
            return null;
        }

        TiendaDTO tiendaDTO = new TiendaDTO();

        tiendaDTO.setId( entity.getId() );
        tiendaDTO.setNombre( entity.getNombre() );
        tiendaDTO.setRuc( entity.getRuc() );
        tiendaDTO.setDireccion( entity.getDireccion() );
        tiendaDTO.setTelefono( entity.getTelefono() );

        return tiendaDTO;
    }

    @Override
    public Tienda toEntity(TiendaDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Tienda.TiendaBuilder tienda = Tienda.builder();

        tienda.id( dto.getId() );
        tienda.nombre( dto.getNombre() );
        tienda.ruc( dto.getRuc() );
        tienda.direccion( dto.getDireccion() );
        tienda.telefono( dto.getTelefono() );

        return tienda.build();
    }

    @Override
    public List<TiendaDTO> toDTOs(List<Tienda> list) {
        if ( list == null ) {
            return null;
        }

        List<TiendaDTO> list1 = new ArrayList<TiendaDTO>( list.size() );
        for ( Tienda tienda : list ) {
            list1.add( toDTO( tienda ) );
        }

        return list1;
    }

    @Override
    public List<Tienda> toEntityList(List<TiendaDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Tienda> list1 = new ArrayList<Tienda>( list.size() );
        for ( TiendaDTO tiendaDTO : list ) {
            list1.add( toEntity( tiendaDTO ) );
        }

        return list1;
    }
}
