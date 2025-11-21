package com.example.proyecto.mappers;

import com.example.proyecto.dto.TipoVehiculoDTO;
import com.example.proyecto.entity.TipoVehiculo;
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
public class TipoVehiculoMapperImpl implements TipoVehiculoMapper {

    @Override
    public TipoVehiculoDTO toDTO(TipoVehiculo entity) {
        if ( entity == null ) {
            return null;
        }

        TipoVehiculoDTO tipoVehiculoDTO = new TipoVehiculoDTO();

        tipoVehiculoDTO.setNombre( entity.getNombre() );

        return tipoVehiculoDTO;
    }

    @Override
    public TipoVehiculo toEntity(TipoVehiculoDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TipoVehiculo.TipoVehiculoBuilder tipoVehiculo = TipoVehiculo.builder();

        tipoVehiculo.nombre( dto.getNombre() );

        return tipoVehiculo.build();
    }

    @Override
    public List<TipoVehiculoDTO> toDTOs(List<TipoVehiculo> list) {
        if ( list == null ) {
            return null;
        }

        List<TipoVehiculoDTO> list1 = new ArrayList<TipoVehiculoDTO>( list.size() );
        for ( TipoVehiculo tipoVehiculo : list ) {
            list1.add( toDTO( tipoVehiculo ) );
        }

        return list1;
    }

    @Override
    public List<TipoVehiculo> toEntityList(List<TipoVehiculoDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<TipoVehiculo> list1 = new ArrayList<TipoVehiculo>( list.size() );
        for ( TipoVehiculoDTO tipoVehiculoDTO : list ) {
            list1.add( toEntity( tipoVehiculoDTO ) );
        }

        return list1;
    }
}
