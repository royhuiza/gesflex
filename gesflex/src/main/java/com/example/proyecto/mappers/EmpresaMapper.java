package com.example.proyecto.mappers;

import com.example.proyecto.dto.EmpresaDTO;
import com.example.proyecto.entity.Empresa;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmpresaMapper extends BaseMappers<Empresa, EmpresaDTO> {
}
