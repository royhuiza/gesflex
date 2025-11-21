package com.example.proyecto.mappers;

import com.example.proyecto.dto.SolicitudVehiculoDTO;
import com.example.proyecto.entity.SolicitudVehiculo;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SolicitudVehiculoMapper extends BaseMappers<SolicitudVehiculo, SolicitudVehiculoDTO> {

    @Mapping(source = "solicitud.id", target = "solicitudId")
    @Mapping(source = "vehiculo.id", target = "vehiculoId")
    @Mapping(source = "chofer.id", target = "choferId")
    SolicitudVehiculoDTO toDTO(SolicitudVehiculo solicitudVehiculo);

    @InheritInverseConfiguration
    SolicitudVehiculo toEntity(SolicitudVehiculoDTO solicitudVehiculoDTO);
}