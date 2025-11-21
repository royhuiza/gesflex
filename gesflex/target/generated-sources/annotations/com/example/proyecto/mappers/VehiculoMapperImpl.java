package com.example.proyecto.mappers;

import com.example.proyecto.dto.VehiculoDTO;
import com.example.proyecto.entity.Empresa;
import com.example.proyecto.entity.EstadoVehiculo;
import com.example.proyecto.entity.TipoVehiculo;
import com.example.proyecto.entity.Vehiculo;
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
public class VehiculoMapperImpl implements VehiculoMapper {

    @Override
    public List<VehiculoDTO> toDTOs(List<Vehiculo> list) {
        if ( list == null ) {
            return null;
        }

        List<VehiculoDTO> list1 = new ArrayList<VehiculoDTO>( list.size() );
        for ( Vehiculo vehiculo : list ) {
            list1.add( toDTO( vehiculo ) );
        }

        return list1;
    }

    @Override
    public List<Vehiculo> toEntityList(List<VehiculoDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Vehiculo> list1 = new ArrayList<Vehiculo>( list.size() );
        for ( VehiculoDTO vehiculoDTO : list ) {
            list1.add( toEntity( vehiculoDTO ) );
        }

        return list1;
    }

    @Override
    public VehiculoDTO toDTO(Vehiculo vehiculo) {
        if ( vehiculo == null ) {
            return null;
        }

        VehiculoDTO vehiculoDTO = new VehiculoDTO();

        vehiculoDTO.setEmpresaId( vehiculoEmpresaId( vehiculo ) );
        vehiculoDTO.setEmpresaRazonSocial( vehiculoEmpresaRazonSocial( vehiculo ) );
        vehiculoDTO.setTipoVehiculoId( vehiculoTipoVehiculoIdTipoVehiculo( vehiculo ) );
        vehiculoDTO.setTipoVehiculoNombre( vehiculoTipoVehiculoNombre( vehiculo ) );
        vehiculoDTO.setEstadoVehiculoId( vehiculoEstadoVehiculoId( vehiculo ) );
        vehiculoDTO.setCapacidadKg( vehiculo.getCapacidadKg() );
        vehiculoDTO.setCapacidadM3( vehiculo.getCapacidadM3() );
        vehiculoDTO.setId( vehiculo.getId() );
        vehiculoDTO.setPlaca( vehiculo.getPlaca() );
        vehiculoDTO.setMarca( vehiculo.getMarca() );
        vehiculoDTO.setModelo( vehiculo.getModelo() );

        return vehiculoDTO;
    }

    @Override
    public Vehiculo toEntity(VehiculoDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Vehiculo.VehiculoBuilder vehiculo = Vehiculo.builder();

        vehiculo.empresa( vehiculoDTOToEmpresa( dto ) );
        vehiculo.tipoVehiculo( vehiculoDTOToTipoVehiculo( dto ) );
        vehiculo.estadoVehiculo( vehiculoDTOToEstadoVehiculo( dto ) );
        vehiculo.capacidadKg( dto.getCapacidadKg() );
        vehiculo.capacidadM3( dto.getCapacidadM3() );
        vehiculo.id( dto.getId() );
        vehiculo.marca( dto.getMarca() );
        vehiculo.placa( dto.getPlaca() );
        vehiculo.modelo( dto.getModelo() );

        return vehiculo.build();
    }

    private Long vehiculoEmpresaId(Vehiculo vehiculo) {
        Empresa empresa = vehiculo.getEmpresa();
        if ( empresa == null ) {
            return null;
        }
        return empresa.getId();
    }

    private String vehiculoEmpresaRazonSocial(Vehiculo vehiculo) {
        Empresa empresa = vehiculo.getEmpresa();
        if ( empresa == null ) {
            return null;
        }
        return empresa.getRazonSocial();
    }

    private Long vehiculoTipoVehiculoIdTipoVehiculo(Vehiculo vehiculo) {
        TipoVehiculo tipoVehiculo = vehiculo.getTipoVehiculo();
        if ( tipoVehiculo == null ) {
            return null;
        }
        return tipoVehiculo.getIdTipoVehiculo();
    }

    private String vehiculoTipoVehiculoNombre(Vehiculo vehiculo) {
        TipoVehiculo tipoVehiculo = vehiculo.getTipoVehiculo();
        if ( tipoVehiculo == null ) {
            return null;
        }
        return tipoVehiculo.getNombre();
    }

    private Long vehiculoEstadoVehiculoId(Vehiculo vehiculo) {
        EstadoVehiculo estadoVehiculo = vehiculo.getEstadoVehiculo();
        if ( estadoVehiculo == null ) {
            return null;
        }
        return estadoVehiculo.getId();
    }

    protected Empresa vehiculoDTOToEmpresa(VehiculoDTO vehiculoDTO) {
        if ( vehiculoDTO == null ) {
            return null;
        }

        Empresa.EmpresaBuilder empresa = Empresa.builder();

        empresa.id( vehiculoDTO.getEmpresaId() );
        empresa.razonSocial( vehiculoDTO.getEmpresaRazonSocial() );

        return empresa.build();
    }

    protected TipoVehiculo vehiculoDTOToTipoVehiculo(VehiculoDTO vehiculoDTO) {
        if ( vehiculoDTO == null ) {
            return null;
        }

        TipoVehiculo.TipoVehiculoBuilder tipoVehiculo = TipoVehiculo.builder();

        tipoVehiculo.idTipoVehiculo( vehiculoDTO.getTipoVehiculoId() );
        tipoVehiculo.nombre( vehiculoDTO.getTipoVehiculoNombre() );

        return tipoVehiculo.build();
    }

    protected EstadoVehiculo vehiculoDTOToEstadoVehiculo(VehiculoDTO vehiculoDTO) {
        if ( vehiculoDTO == null ) {
            return null;
        }

        EstadoVehiculo.EstadoVehiculoBuilder estadoVehiculo = EstadoVehiculo.builder();

        estadoVehiculo.id( vehiculoDTO.getEstadoVehiculoId() );

        return estadoVehiculo.build();
    }
}
