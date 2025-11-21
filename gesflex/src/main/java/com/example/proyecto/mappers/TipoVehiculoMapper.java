package com.example.proyecto.mappers;

import com.example.proyecto.dto.TipoVehiculoDTO;
import com.example.proyecto.entity.TipoVehiculo;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TipoVehiculoMapper extends BaseMappers<TipoVehiculo, TipoVehiculoDTO> {
}
