package com.example.proyecto.service.impl;

import com.example.proyecto.controller.exceptions.ResourceNotFoundException;
import com.example.proyecto.dto.VehiculoDTO;
import com.example.proyecto.entity.Empresa;
import com.example.proyecto.entity.EstadoVehiculo;
import com.example.proyecto.entity.TipoVehiculo;
import com.example.proyecto.entity.Vehiculo;
import com.example.proyecto.mappers.VehiculoMapper;
import com.example.proyecto.repository.EmpresaRepository;
import com.example.proyecto.repository.EstadoVehiculoRepository;
import com.example.proyecto.repository.TipoVehiculoRepository;
import com.example.proyecto.repository.VehiculoRepository;
import com.example.proyecto.service.service.VehiculoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehiculoServiceImpl implements VehiculoService {

    private final VehiculoRepository vehiculoRepository;
    private final VehiculoMapper vehiculoMapper;
    private final EmpresaRepository empresaRepository;
    private final TipoVehiculoRepository tipoVehiculoRepository;
    private final EstadoVehiculoRepository estadoVehiculoRepository;

    public VehiculoServiceImpl(VehiculoRepository vehiculoRepository,
                               VehiculoMapper vehiculoMapper,
                               EmpresaRepository empresaRepository,
                               TipoVehiculoRepository tipoVehiculoRepository,
                               EstadoVehiculoRepository estadoVehiculoRepository) {
        this.vehiculoRepository = vehiculoRepository;
        this.vehiculoMapper = vehiculoMapper;
        this.empresaRepository = empresaRepository;
        this.tipoVehiculoRepository = tipoVehiculoRepository;
        this.estadoVehiculoRepository = estadoVehiculoRepository;
    }

    @Override
    public VehiculoDTO create(VehiculoDTO vehiculoDTO) throws ServiceException {
        try {
            Empresa empresa = empresaRepository.findById(vehiculoDTO.getEmpresaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + vehiculoDTO.getEmpresaId()));

            TipoVehiculo tipoVehiculo = tipoVehiculoRepository.findById(vehiculoDTO.getTipoVehiculoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Tipo de vehículo no encontrado con ID: " + vehiculoDTO.getTipoVehiculoId()));

            EstadoVehiculo estadoVehiculo = estadoVehiculoRepository.findById(vehiculoDTO.getEstadoVehiculoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Estado de vehículo no encontrado con ID: " + vehiculoDTO.getEstadoVehiculoId()));

            Vehiculo vehiculo = vehiculoMapper.toEntity(vehiculoDTO);
            vehiculo.setEmpresa(empresa);
            vehiculo.setTipoVehiculo(tipoVehiculo);
            vehiculo.setEstadoVehiculo(estadoVehiculo);

            Vehiculo saved = vehiculoRepository.save(vehiculo);
            return vehiculoMapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear el vehículo: " + e.getMessage(), e);
        }
    }

    @Override
    public VehiculoDTO update(Long id, VehiculoDTO vehiculoDTO) throws ServiceException {
        try {
            Vehiculo vehiculo = vehiculoRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Vehículo no encontrado con ID: " + id));

            Empresa empresa = empresaRepository.findById(vehiculoDTO.getEmpresaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + vehiculoDTO.getEmpresaId()));

            TipoVehiculo tipoVehiculo = tipoVehiculoRepository.findById(vehiculoDTO.getTipoVehiculoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Tipo de vehículo no encontrado con ID: " + vehiculoDTO.getTipoVehiculoId()));

            EstadoVehiculo estadoVehiculo = estadoVehiculoRepository.findById(vehiculoDTO.getEstadoVehiculoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Estado de vehículo no encontrado con ID: " + vehiculoDTO.getEstadoVehiculoId()));

            vehiculo.setEmpresa(empresa);
            vehiculo.setTipoVehiculo(tipoVehiculo);
            vehiculo.setEstadoVehiculo(estadoVehiculo);
            vehiculo.setMarca(vehiculoDTO.getMarca());
            vehiculo.setPlaca(vehiculoDTO.getPlaca());
            vehiculo.setModelo(vehiculoDTO.getModelo());
            vehiculo.setCapacidadKg(vehiculoDTO.getCapacidadKg());
            vehiculo.setCapacidadM3(vehiculoDTO.getCapacidadM3());

            Vehiculo actualizado = vehiculoRepository.save(vehiculo);
            return vehiculoMapper.toDTO(actualizado);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar el vehículo: " + e.getMessage(), e);
        }
    }

    @Override
    public VehiculoDTO findById(Long id) throws ServiceException {
        try {
            Vehiculo vehiculo = vehiculoRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Vehículo no encontrado con ID: " + id));
            return vehiculoMapper.toDTO(vehiculo);
        } catch (Exception e) {
            throw new ServiceException("Error al buscar el vehículo con ID: " + id, e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!vehiculoRepository.existsById(id)) {
                throw new ResourceNotFoundException("Vehículo no encontrado con ID: " + id);
            }
            vehiculoRepository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el vehículo con ID: " + id, e);
        }
    }

    // 🔹 TODOS LOS VEHÍCULOS
    @Override
    public List<VehiculoDTO> findAll() throws ServiceException {
        try {
            List<Vehiculo> lista = vehiculoRepository.findAll();
            System.out.println("🚗 TOTAL DE VEHÍCULOS EN BD: " + lista.size());
            return vehiculoMapper.toDTOs(lista);
        } catch (Exception e) {
            throw new ServiceException("Error al listar los vehículos: " + e.getMessage(), e);
        }
    }

    // 🔹 SOLO DISPONIBLES - VERSIÓN MEJORADA CON DEBUG
    @Override
    public List<VehiculoDTO> findDisponibles() throws ServiceException {
        try {
            System.out.println("🔍 INICIANDO BÚSQUEDA DE VEHÍCULOS DISPONIBLES...");

            // 1. Verificar todos los estados existentes en la BD
            List<EstadoVehiculo> todosEstados = estadoVehiculoRepository.findAll();
            System.out.println("📊 ESTADOS DE VEHÍCULO EXISTENTES EN BD:");
            if (todosEstados.isEmpty()) {
                System.out.println("   ⚠️ NO HAY ESTADOS REGISTRADOS");
            } else {
                todosEstados.forEach(estado ->
                        System.out.println("   - ID: " + estado.getId() + " | Descripción: '" + estado.getDescripcion() + "'")
                );
            }

            // 2. Verificar todos los vehículos y sus estados
            List<Vehiculo> todosVehiculos = vehiculoRepository.findAll();
            System.out.println("📋 TOTAL DE VEHÍCULOS EN BD: " + todosVehiculos.size());
            if (!todosVehiculos.isEmpty()) {
                System.out.println("📝 DETALLE DE VEHÍCULOS:");
                todosVehiculos.forEach(v -> {
                    String estadoDesc = (v.getEstadoVehiculo() != null) ?
                            v.getEstadoVehiculo().getDescripcion() : "NULO";
                    System.out.println("   - Placa: " + v.getPlaca() + " | Estado: '" + estadoDesc + "'");
                });
            }

            List<Vehiculo> vehiculosDisponibles;

            // INTENTO 1: Buscar por descripción exacta "Disponible"
            System.out.println("🔄 INTENTO 1: Buscando por descripción 'Disponible'...");
            vehiculosDisponibles = vehiculoRepository.findByEstadoVehiculo_Descripcion("Disponible");
            System.out.println("   ✅ Encontrados: " + vehiculosDisponibles.size());

            // INTENTO 2: Si no encuentra, buscar por "disponible" (minúsculas)
            if (vehiculosDisponibles.isEmpty()) {
                System.out.println("🔄 INTENTO 2: Buscando por descripción 'disponible' (minúsculas)...");
                vehiculosDisponibles = vehiculoRepository.findByEstadoVehiculo_Descripcion("disponible");
                System.out.println("   ✅ Encontrados: " + vehiculosDisponibles.size());
            }

            // INTENTO 3: Si aún no encuentra, buscar por ID del estado (1 = Disponible)
            if (vehiculosDisponibles.isEmpty()) {
                System.out.println("🔄 INTENTO 3: Buscando por ID de estado 1...");
                vehiculosDisponibles = vehiculoRepository.findByEstadoVehiculo_Id(1L);
                System.out.println("   ✅ Encontrados: " + vehiculosDisponibles.size());
            }

            // INTENTO 4: Buscar por ID del estado 2
            if (vehiculosDisponibles.isEmpty()) {
                System.out.println("🔄 INTENTO 4: Buscando por ID de estado 2...");
                vehiculosDisponibles = vehiculoRepository.findByEstadoVehiculo_Id(2L);
                System.out.println("   ✅ Encontrados: " + vehiculosDisponibles.size());
            }

            // INTENTO 5: Último recurso - filtrar manualmente
            if (vehiculosDisponibles.isEmpty()) {
                System.out.println("🔄 INTENTO 5: Filtrando manualmente...");
                vehiculosDisponibles = todosVehiculos.stream()
                        .filter(v -> v.getEstadoVehiculo() != null &&
                                v.getEstadoVehiculo().getDescripcion() != null &&
                                (v.getEstadoVehiculo().getDescripcion().toLowerCase().contains("dispon") ||
                                        v.getEstadoVehiculo().getDescripcion().toLowerCase().contains("activo") ||
                                        v.getEstadoVehiculo().getDescripcion().toLowerCase().contains("libre")))
                        .toList();
                System.out.println("   ✅ Encontrados: " + vehiculosDisponibles.size());
            }

            // 3. Mostrar resultados finales
            System.out.println("🎯 RESULTADO FINAL - VEHÍCULOS DISPONIBLES: " + vehiculosDisponibles.size());
            if (!vehiculosDisponibles.isEmpty()) {
                System.out.println("📋 LISTA DE VEHÍCULOS DISPONIBLES ENCONTRADOS:");
                vehiculosDisponibles.forEach(v -> {
                    String estadoDesc = (v.getEstadoVehiculo() != null) ?
                            v.getEstadoVehiculo().getDescripcion() : "NULO";
                    System.out.println("   ✅ " + v.getPlaca() + " - " + v.getMarca() + " " + v.getModelo() +
                            " | Estado: '" + estadoDesc + "'");
                });
            } else {
                System.out.println("   ⚠️ NO SE ENCONTRARON VEHÍCULOS DISPONIBLES");
            }

            return vehiculoMapper.toDTOs(vehiculosDisponibles);

        } catch (Exception e) {
            System.err.println("❌ ERROR CRÍTICO al buscar vehículos disponibles: " + e.getMessage());
            e.printStackTrace();
            throw new ServiceException("Error al listar vehículos disponibles: " + e.getMessage(), e);
        }
    }
}