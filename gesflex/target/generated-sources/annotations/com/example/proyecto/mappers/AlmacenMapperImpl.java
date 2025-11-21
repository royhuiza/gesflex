package com.example.proyecto.mappers;

import com.example.proyecto.dto.AlmacenDTO;
import com.example.proyecto.entity.Almacen;
import com.example.proyecto.entity.Empresa;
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
public class AlmacenMapperImpl implements AlmacenMapper {

    @Override
    public List<AlmacenDTO> toDTOs(List<Almacen> list) {
        if ( list == null ) {
            return null;
        }

        List<AlmacenDTO> list1 = new ArrayList<AlmacenDTO>( list.size() );
        for ( Almacen almacen : list ) {
            list1.add( toDTO( almacen ) );
        }

        return list1;
    }

    @Override
    public List<Almacen> toEntityList(List<AlmacenDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Almacen> list1 = new ArrayList<Almacen>( list.size() );
        for ( AlmacenDTO almacenDTO : list ) {
            list1.add( toEntity( almacenDTO ) );
        }

        return list1;
    }

    @Override
    public AlmacenDTO toDTO(Almacen almacen) {
        if ( almacen == null ) {
            return null;
        }

        AlmacenDTO almacenDTO = new AlmacenDTO();

        almacenDTO.setEmpresaId( almacenEmpresaId( almacen ) );
        almacenDTO.setId( almacen.getId() );
        almacenDTO.setNombre( almacen.getNombre() );
        almacenDTO.setPuertaCarga( almacen.getPuertaCarga() );
        almacenDTO.setContactoNombre( almacen.getContactoNombre() );
        almacenDTO.setContactoTelefono( almacen.getContactoTelefono() );
        almacenDTO.setDireccion( almacen.getDireccion() );

        return almacenDTO;
    }

    @Override
    public Almacen toEntity(AlmacenDTO almacenDTO) {
        if ( almacenDTO == null ) {
            return null;
        }

        Almacen.AlmacenBuilder almacen = Almacen.builder();

        almacen.empresa( almacenDTOToEmpresa( almacenDTO ) );
        almacen.id( almacenDTO.getId() );
        almacen.nombre( almacenDTO.getNombre() );
        almacen.puertaCarga( almacenDTO.getPuertaCarga() );
        almacen.contactoNombre( almacenDTO.getContactoNombre() );
        almacen.contactoTelefono( almacenDTO.getContactoTelefono() );
        almacen.direccion( almacenDTO.getDireccion() );

        return almacen.build();
    }

    private Long almacenEmpresaId(Almacen almacen) {
        Empresa empresa = almacen.getEmpresa();
        if ( empresa == null ) {
            return null;
        }
        return empresa.getId();
    }

    protected Empresa almacenDTOToEmpresa(AlmacenDTO almacenDTO) {
        if ( almacenDTO == null ) {
            return null;
        }

        Empresa.EmpresaBuilder empresa = Empresa.builder();

        empresa.id( almacenDTO.getEmpresaId() );

        return empresa.build();
    }
}
