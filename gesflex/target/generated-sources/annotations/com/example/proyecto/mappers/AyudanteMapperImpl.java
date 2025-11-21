package com.example.proyecto.mappers;

import com.example.proyecto.dto.AyudanteDTO;
import com.example.proyecto.entity.Ayudante;
import com.example.proyecto.entity.Persona;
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
public class AyudanteMapperImpl implements AyudanteMapper {

    @Override
    public List<AyudanteDTO> toDTOs(List<Ayudante> list) {
        if ( list == null ) {
            return null;
        }

        List<AyudanteDTO> list1 = new ArrayList<AyudanteDTO>( list.size() );
        for ( Ayudante ayudante : list ) {
            list1.add( toDTO( ayudante ) );
        }

        return list1;
    }

    @Override
    public List<Ayudante> toEntityList(List<AyudanteDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Ayudante> list1 = new ArrayList<Ayudante>( list.size() );
        for ( AyudanteDTO ayudanteDTO : list ) {
            list1.add( toEntity( ayudanteDTO ) );
        }

        return list1;
    }

    @Override
    public AyudanteDTO toDTO(Ayudante ayudante) {
        if ( ayudante == null ) {
            return null;
        }

        AyudanteDTO ayudanteDTO = new AyudanteDTO();

        ayudanteDTO.setPersonaId( ayudantePersonaId( ayudante ) );
        ayudanteDTO.setId( ayudante.getId() );
        ayudanteDTO.setActivo( ayudante.getActivo() );

        return ayudanteDTO;
    }

    @Override
    public Ayudante toEntity(AyudanteDTO ayudanteDTO) {
        if ( ayudanteDTO == null ) {
            return null;
        }

        Ayudante.AyudanteBuilder ayudante = Ayudante.builder();

        ayudante.persona( ayudanteDTOToPersona( ayudanteDTO ) );
        ayudante.id( ayudanteDTO.getId() );
        ayudante.activo( ayudanteDTO.getActivo() );

        return ayudante.build();
    }

    private Long ayudantePersonaId(Ayudante ayudante) {
        Persona persona = ayudante.getPersona();
        if ( persona == null ) {
            return null;
        }
        return persona.getId();
    }

    protected Persona ayudanteDTOToPersona(AyudanteDTO ayudanteDTO) {
        if ( ayudanteDTO == null ) {
            return null;
        }

        Persona.PersonaBuilder persona = Persona.builder();

        persona.id( ayudanteDTO.getPersonaId() );

        return persona.build();
    }
}
