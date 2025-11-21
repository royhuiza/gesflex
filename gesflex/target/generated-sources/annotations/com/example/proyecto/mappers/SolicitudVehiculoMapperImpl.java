package com.example.proyecto.mappers;

import com.example.proyecto.dto.SolicitudVehiculoDTO;
import com.example.proyecto.entity.Chofer;
import com.example.proyecto.entity.Solicitud;
import com.example.proyecto.entity.SolicitudVehiculo;
import com.example.proyecto.entity.Vehiculo;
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
public class SolicitudVehiculoMapperImpl implements SolicitudVehiculoMapper {

    @Override
    public List<SolicitudVehiculoDTO> toDTOs(List<SolicitudVehiculo> list) {
        if ( list == null ) {
            return null;
        }

        List<SolicitudVehiculoDTO> list1 = new ArrayList<SolicitudVehiculoDTO>( list.size() );
        for ( SolicitudVehiculo solicitudVehiculo : list ) {
            list1.add( toDTO( solicitudVehiculo ) );
        }

        return list1;
    }

    @Override
    public List<SolicitudVehiculo> toEntityList(List<SolicitudVehiculoDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<SolicitudVehiculo> list1 = new ArrayList<SolicitudVehiculo>( list.size() );
        for ( SolicitudVehiculoDTO solicitudVehiculoDTO : list ) {
            list1.add( toEntity( solicitudVehiculoDTO ) );
        }

        return list1;
    }

    @Override
    public SolicitudVehiculoDTO toDTO(SolicitudVehiculo solicitudVehiculo) {
        if ( solicitudVehiculo == null ) {
            return null;
        }

        SolicitudVehiculoDTO solicitudVehiculoDTO = new SolicitudVehiculoDTO();

        solicitudVehiculoDTO.setSolicitudId( solicitudVehiculoSolicitudId( solicitudVehiculo ) );
        solicitudVehiculoDTO.setVehiculoId( solicitudVehiculoVehiculoId( solicitudVehiculo ) );
        solicitudVehiculoDTO.setChoferId( solicitudVehiculoChoferId( solicitudVehiculo ) );
        solicitudVehiculoDTO.setEstadoVehiculoSol( solicitudVehiculo.getEstadoVehiculoSol() );
        solicitudVehiculoDTO.setFechaAsignacion( solicitudVehiculo.getFechaAsignacion() );

        return solicitudVehiculoDTO;
    }

    @Override
    public SolicitudVehiculo toEntity(SolicitudVehiculoDTO solicitudVehiculoDTO) {
        if ( solicitudVehiculoDTO == null ) {
            return null;
        }

        SolicitudVehiculo.SolicitudVehiculoBuilder solicitudVehiculo = SolicitudVehiculo.builder();

        solicitudVehiculo.solicitud( solicitudVehiculoDTOToSolicitud( solicitudVehiculoDTO ) );
        solicitudVehiculo.vehiculo( solicitudVehiculoDTOToVehiculo( solicitudVehiculoDTO ) );
        solicitudVehiculo.chofer( solicitudVehiculoDTOToChofer( solicitudVehiculoDTO ) );
        solicitudVehiculo.estadoVehiculoSol( solicitudVehiculoDTO.getEstadoVehiculoSol() );
        solicitudVehiculo.fechaAsignacion( solicitudVehiculoDTO.getFechaAsignacion() );

        return solicitudVehiculo.build();
    }

    private Long solicitudVehiculoSolicitudId(SolicitudVehiculo solicitudVehiculo) {
        Solicitud solicitud = solicitudVehiculo.getSolicitud();
        if ( solicitud == null ) {
            return null;
        }
        return solicitud.getId();
    }

    private Long solicitudVehiculoVehiculoId(SolicitudVehiculo solicitudVehiculo) {
        Vehiculo vehiculo = solicitudVehiculo.getVehiculo();
        if ( vehiculo == null ) {
            return null;
        }
        return vehiculo.getId();
    }

    private Long solicitudVehiculoChoferId(SolicitudVehiculo solicitudVehiculo) {
        Chofer chofer = solicitudVehiculo.getChofer();
        if ( chofer == null ) {
            return null;
        }
        return chofer.getId();
    }

    protected Solicitud solicitudVehiculoDTOToSolicitud(SolicitudVehiculoDTO solicitudVehiculoDTO) {
        if ( solicitudVehiculoDTO == null ) {
            return null;
        }

        Solicitud.SolicitudBuilder solicitud = Solicitud.builder();

        solicitud.id( solicitudVehiculoDTO.getSolicitudId() );

        return solicitud.build();
    }

    protected Vehiculo solicitudVehiculoDTOToVehiculo(SolicitudVehiculoDTO solicitudVehiculoDTO) {
        if ( solicitudVehiculoDTO == null ) {
            return null;
        }

        Vehiculo.VehiculoBuilder vehiculo = Vehiculo.builder();

        vehiculo.id( solicitudVehiculoDTO.getVehiculoId() );

        return vehiculo.build();
    }

    protected Chofer solicitudVehiculoDTOToChofer(SolicitudVehiculoDTO solicitudVehiculoDTO) {
        if ( solicitudVehiculoDTO == null ) {
            return null;
        }

        Chofer.ChoferBuilder chofer = Chofer.builder();

        chofer.id( solicitudVehiculoDTO.getChoferId() );

        return chofer.build();
    }
}
