package com.example.proyecto.mappers;

import com.example.proyecto.dto.EmpresaDTO;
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
public class EmpresaMapperImpl implements EmpresaMapper {

    @Override
    public EmpresaDTO toDTO(Empresa entity) {
        if ( entity == null ) {
            return null;
        }

        EmpresaDTO empresaDTO = new EmpresaDTO();

        empresaDTO.setId( entity.getId() );
        empresaDTO.setRuc( entity.getRuc() );
        empresaDTO.setRazonSocial( entity.getRazonSocial() );
        empresaDTO.setDireccion( entity.getDireccion() );
        empresaDTO.setTelefono( entity.getTelefono() );
        empresaDTO.setRepresentanteLegal( entity.getRepresentanteLegal() );

        return empresaDTO;
    }

    @Override
    public Empresa toEntity(EmpresaDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Empresa.EmpresaBuilder empresa = Empresa.builder();

        empresa.id( dto.getId() );
        empresa.ruc( dto.getRuc() );
        empresa.razonSocial( dto.getRazonSocial() );
        empresa.direccion( dto.getDireccion() );
        empresa.telefono( dto.getTelefono() );
        empresa.representanteLegal( dto.getRepresentanteLegal() );

        return empresa.build();
    }

    @Override
    public List<EmpresaDTO> toDTOs(List<Empresa> list) {
        if ( list == null ) {
            return null;
        }

        List<EmpresaDTO> list1 = new ArrayList<EmpresaDTO>( list.size() );
        for ( Empresa empresa : list ) {
            list1.add( toDTO( empresa ) );
        }

        return list1;
    }

    @Override
    public List<Empresa> toEntityList(List<EmpresaDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Empresa> list1 = new ArrayList<Empresa>( list.size() );
        for ( EmpresaDTO empresaDTO : list ) {
            list1.add( toEntity( empresaDTO ) );
        }

        return list1;
    }
}
