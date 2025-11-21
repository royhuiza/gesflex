package com.example.proyecto.mappers;

import com.example.proyecto.dto.UsuarioDTO;
import com.example.proyecto.entity.Usuario;
import com.example.proyecto.mappers.base.BaseMappers;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper extends BaseMappers<Usuario, UsuarioDTO> {

    @Mapping(source = "persona.id", target = "personaId")
    UsuarioDTO toDTO(Usuario usuario);

    @InheritInverseConfiguration
    Usuario toEntity(UsuarioDTO usuarioDTO);
}
