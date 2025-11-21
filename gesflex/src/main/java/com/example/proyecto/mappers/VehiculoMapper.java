package com.example.proyecto.mappers;

import com.example.proyecto.dto.VehiculoDTO;
import com.example.proyecto.entity.Vehiculo;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface VehiculoMapper extends BaseMappers<Vehiculo, VehiculoDTO> {

    @Mapping(source = "empresa.id", target = "empresaId")
    @Mapping(source = "empresa.razonSocial", target = "empresaRazonSocial")

    @Mapping(source = "tipoVehiculo.idTipoVehiculo", target = "tipoVehiculoId")
    @Mapping(source = "tipoVehiculo.nombre", target = "tipoVehiculoNombre")

    @Mapping(source = "estadoVehiculo.id", target = "estadoVehiculoId")

    @Mapping(source = "capacidadKg", target = "capacidadKg")
    @Mapping(source = "capacidadM3", target = "capacidadM3")

    VehiculoDTO toDTO(Vehiculo vehiculo);

    @InheritInverseConfiguration
    Vehiculo toEntity(VehiculoDTO dto);
}

