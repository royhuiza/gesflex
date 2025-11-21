package com.example.proyecto.mappers;

import com.example.proyecto.dto.RolDTO;
import com.example.proyecto.entity.Rol;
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
public class RolMapperImpl implements RolMapper {

    @Override
    public RolDTO toDTO(Rol entity) {
        if ( entity == null ) {
            return null;
        }

        RolDTO rolDTO = new RolDTO();

        rolDTO.setId( entity.getId() );
        rolDTO.setNombreRol( entity.getNombreRol() );

        return rolDTO;
    }

    @Override
    public Rol toEntity(RolDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Rol.RolBuilder rol = Rol.builder();

        rol.id( dto.getId() );
        rol.nombreRol( dto.getNombreRol() );

        return rol.build();
    }

    @Override
    public List<RolDTO> toDTOs(List<Rol> list) {
        if ( list == null ) {
            return null;
        }

        List<RolDTO> list1 = new ArrayList<RolDTO>( list.size() );
        for ( Rol rol : list ) {
            list1.add( toDTO( rol ) );
        }

        return list1;
    }

    @Override
    public List<Rol> toEntityList(List<RolDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Rol> list1 = new ArrayList<Rol>( list.size() );
        for ( RolDTO rolDTO : list ) {
            list1.add( toEntity( rolDTO ) );
        }

        return list1;
    }
}
