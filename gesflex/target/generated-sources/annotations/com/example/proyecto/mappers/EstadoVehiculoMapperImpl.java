package com.example.proyecto.mappers;

import com.example.proyecto.dto.EstadoVehiculoDTO;
import com.example.proyecto.entity.EstadoVehiculo;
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
public class EstadoVehiculoMapperImpl implements EstadoVehiculoMapper {

    @Override
    public EstadoVehiculoDTO toDTO(EstadoVehiculo entity) {
        if ( entity == null ) {
            return null;
        }

        EstadoVehiculoDTO estadoVehiculoDTO = new EstadoVehiculoDTO();

        estadoVehiculoDTO.setId( entity.getId() );
        estadoVehiculoDTO.setDescripcion( entity.getDescripcion() );

        return estadoVehiculoDTO;
    }

    @Override
    public EstadoVehiculo toEntity(EstadoVehiculoDTO dto) {
        if ( dto == null ) {
            return null;
        }

        EstadoVehiculo.EstadoVehiculoBuilder estadoVehiculo = EstadoVehiculo.builder();

        estadoVehiculo.id( dto.getId() );
        estadoVehiculo.descripcion( dto.getDescripcion() );

        return estadoVehiculo.build();
    }

    @Override
    public List<EstadoVehiculoDTO> toDTOs(List<EstadoVehiculo> list) {
        if ( list == null ) {
            return null;
        }

        List<EstadoVehiculoDTO> list1 = new ArrayList<EstadoVehiculoDTO>( list.size() );
        for ( EstadoVehiculo estadoVehiculo : list ) {
            list1.add( toDTO( estadoVehiculo ) );
        }

        return list1;
    }

    @Override
    public List<EstadoVehiculo> toEntityList(List<EstadoVehiculoDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<EstadoVehiculo> list1 = new ArrayList<EstadoVehiculo>( list.size() );
        for ( EstadoVehiculoDTO estadoVehiculoDTO : list ) {
            list1.add( toEntity( estadoVehiculoDTO ) );
        }

        return list1;
    }
}
