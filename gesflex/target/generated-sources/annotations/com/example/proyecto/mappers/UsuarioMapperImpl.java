package com.example.proyecto.mappers;

import com.example.proyecto.dto.UsuarioDTO;
import com.example.proyecto.entity.Persona;
import com.example.proyecto.entity.Usuario;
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
public class UsuarioMapperImpl implements UsuarioMapper {

    @Override
    public List<UsuarioDTO> toDTOs(List<Usuario> list) {
        if ( list == null ) {
            return null;
        }

        List<UsuarioDTO> list1 = new ArrayList<UsuarioDTO>( list.size() );
        for ( Usuario usuario : list ) {
            list1.add( toDTO( usuario ) );
        }

        return list1;
    }

    @Override
    public List<Usuario> toEntityList(List<UsuarioDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Usuario> list1 = new ArrayList<Usuario>( list.size() );
        for ( UsuarioDTO usuarioDTO : list ) {
            list1.add( toEntity( usuarioDTO ) );
        }

        return list1;
    }

    @Override
    public UsuarioDTO toDTO(Usuario usuario) {
        if ( usuario == null ) {
            return null;
        }

        UsuarioDTO usuarioDTO = new UsuarioDTO();

        usuarioDTO.setPersonaId( usuarioPersonaId( usuario ) );
        usuarioDTO.setId( usuario.getId() );
        usuarioDTO.setContrasena( usuario.getContrasena() );
        usuarioDTO.setEstado( usuario.getEstado() );

        return usuarioDTO;
    }

    @Override
    public Usuario toEntity(UsuarioDTO usuarioDTO) {
        if ( usuarioDTO == null ) {
            return null;
        }

        Usuario.UsuarioBuilder usuario = Usuario.builder();

        usuario.persona( usuarioDTOToPersona( usuarioDTO ) );
        usuario.id( usuarioDTO.getId() );
        usuario.contrasena( usuarioDTO.getContrasena() );
        usuario.estado( usuarioDTO.getEstado() );

        return usuario.build();
    }

    private Long usuarioPersonaId(Usuario usuario) {
        Persona persona = usuario.getPersona();
        if ( persona == null ) {
            return null;
        }
        return persona.getId();
    }

    protected Persona usuarioDTOToPersona(UsuarioDTO usuarioDTO) {
        if ( usuarioDTO == null ) {
            return null;
        }

        Persona.PersonaBuilder persona = Persona.builder();

        persona.id( usuarioDTO.getPersonaId() );

        return persona.build();
    }
}
