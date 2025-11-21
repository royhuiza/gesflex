package com.example.proyecto.mappers;

import com.example.proyecto.dto.PersonaDTO;
import com.example.proyecto.entity.Persona;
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
public class PersonaMapperImpl implements PersonaMapper {

    @Override
    public PersonaDTO toDTO(Persona entity) {
        if ( entity == null ) {
            return null;
        }

        PersonaDTO personaDTO = new PersonaDTO();

        personaDTO.setId( entity.getId() );
        personaDTO.setNombre( entity.getNombre() );
        personaDTO.setApellido( entity.getApellido() );
        personaDTO.setDni( entity.getDni() );
        personaDTO.setEmail( entity.getEmail() );
        personaDTO.setTelefono( entity.getTelefono() );
        personaDTO.setFechaNacimiento( entity.getFechaNacimiento() );

        return personaDTO;
    }

    @Override
    public Persona toEntity(PersonaDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Persona.PersonaBuilder persona = Persona.builder();

        persona.id( dto.getId() );
        persona.nombre( dto.getNombre() );
        persona.apellido( dto.getApellido() );
        persona.dni( dto.getDni() );
        persona.email( dto.getEmail() );
        persona.telefono( dto.getTelefono() );
        persona.fechaNacimiento( dto.getFechaNacimiento() );

        return persona.build();
    }

    @Override
    public List<PersonaDTO> toDTOs(List<Persona> list) {
        if ( list == null ) {
            return null;
        }

        List<PersonaDTO> list1 = new ArrayList<PersonaDTO>( list.size() );
        for ( Persona persona : list ) {
            list1.add( toDTO( persona ) );
        }

        return list1;
    }

    @Override
    public List<Persona> toEntityList(List<PersonaDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Persona> list1 = new ArrayList<Persona>( list.size() );
        for ( PersonaDTO personaDTO : list ) {
            list1.add( toEntity( personaDTO ) );
        }

        return list1;
    }
}
