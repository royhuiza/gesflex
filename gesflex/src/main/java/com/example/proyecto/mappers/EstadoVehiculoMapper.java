package com.example.proyecto.mappers;

import com.example.proyecto.dto.EstadoVehiculoDTO;
import com.example.proyecto.entity.EstadoVehiculo;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EstadoVehiculoMapper extends BaseMappers<EstadoVehiculo, EstadoVehiculoDTO> {
}
