package com.example.proyecto.mappers;

import com.example.proyecto.dto.ChoferDTO;
import com.example.proyecto.entity.Chofer;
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
public class ChoferMapperImpl implements ChoferMapper {

    @Override
    public List<ChoferDTO> toDTOs(List<Chofer> list) {
        if ( list == null ) {
            return null;
        }

        List<ChoferDTO> list1 = new ArrayList<ChoferDTO>( list.size() );
        for ( Chofer chofer : list ) {
            list1.add( toDTO( chofer ) );
        }

        return list1;
    }

    @Override
    public List<Chofer> toEntityList(List<ChoferDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Chofer> list1 = new ArrayList<Chofer>( list.size() );
        for ( ChoferDTO choferDTO : list ) {
            list1.add( toEntity( choferDTO ) );
        }

        return list1;
    }

    @Override
    public ChoferDTO toDTO(Chofer chofer) {
        if ( chofer == null ) {
            return null;
        }

        ChoferDTO choferDTO = new ChoferDTO();

        choferDTO.setPersonaId( choferPersonaId( chofer ) );
        choferDTO.setId( chofer.getId() );
        choferDTO.setLicencia( chofer.getLicencia() );
        choferDTO.setCategoria( chofer.getCategoria() );
        choferDTO.setActivo( chofer.getActivo() );

        return choferDTO;
    }

    @Override
    public Chofer toEntity(ChoferDTO choferDTO) {
        if ( choferDTO == null ) {
            return null;
        }

        Chofer.ChoferBuilder chofer = Chofer.builder();

        chofer.persona( choferDTOToPersona( choferDTO ) );
        chofer.id( choferDTO.getId() );
        chofer.licencia( choferDTO.getLicencia() );
        chofer.categoria( choferDTO.getCategoria() );
        chofer.activo( choferDTO.getActivo() );

        return chofer.build();
    }

    private Long choferPersonaId(Chofer chofer) {
        Persona persona = chofer.getPersona();
        if ( persona == null ) {
            return null;
        }
        return persona.getId();
    }

    protected Persona choferDTOToPersona(ChoferDTO choferDTO) {
        if ( choferDTO == null ) {
            return null;
        }

        Persona.PersonaBuilder persona = Persona.builder();

        persona.id( choferDTO.getPersonaId() );

        return persona.build();
    }
}
