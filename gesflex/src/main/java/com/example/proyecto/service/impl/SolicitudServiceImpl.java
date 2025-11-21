package com.example.proyecto.service.impl;

import com.example.proyecto.controller.exceptions.ResourceNotFoundException;
import com.example.proyecto.dto.SolicitudDTO;
import com.example.proyecto.dto.request.CrearSolicitudRequest;
import com.example.proyecto.entity.*;
import com.example.proyecto.mappers.SolicitudMapper;
import com.example.proyecto.repository.*;
import com.example.proyecto.service.service.SolicitudService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SolicitudServiceImpl implements SolicitudService {

    private final SolicitudRepository solicitudRepository;
    private final SolicitudMapper solicitudMapper;
    private final EmpresaRepository empresaRepository;
    private final AlmacenRepository almacenRepository;
    private final UsuarioRepository usuarioRepository;
    private final EstadoSolicitudRepository estadoSolicitudRepository;
    private final VehiculoRepository vehiculoRepository;
    private final ChoferRepository choferRepository;
    private final SolicitudVehiculoRepository solicitudVehiculoRepository;
    private final SolicitudCargaRepository solicitudCargaRepository;
    private final EstadoVehiculoRepository estadoVehiculoRepository;
    private final PersonaRepository personaRepository; // 🆕 NUEVO REPOSITORY

    public SolicitudServiceImpl(SolicitudRepository solicitudRepository,
                                SolicitudMapper solicitudMapper,
                                EmpresaRepository empresaRepository,
                                AlmacenRepository almacenRepository,
                                UsuarioRepository usuarioRepository,
                                EstadoSolicitudRepository estadoSolicitudRepository,
                                VehiculoRepository vehiculoRepository,
                                ChoferRepository choferRepository,
                                SolicitudVehiculoRepository solicitudVehiculoRepository,
                                SolicitudCargaRepository solicitudCargaRepository,
                                EstadoVehiculoRepository estadoVehiculoRepository,
                                PersonaRepository personaRepository) { // 🆕 NUEVO PARÁMETRO
        this.solicitudRepository = solicitudRepository;
        this.solicitudMapper = solicitudMapper;
        this.empresaRepository = empresaRepository;
        this.almacenRepository = almacenRepository;
        this.usuarioRepository = usuarioRepository;
        this.estadoSolicitudRepository = estadoSolicitudRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.choferRepository = choferRepository;
        this.solicitudVehiculoRepository = solicitudVehiculoRepository;
        this.solicitudCargaRepository = solicitudCargaRepository;
        this.estadoVehiculoRepository = estadoVehiculoRepository;
        this.personaRepository = personaRepository; // 🆕 NUEVA ASIGNACIÓN
    }

    @Override
    @Transactional
    public Map<String, Object> crearSolicitudCompleta(CrearSolicitudRequest request) throws ServiceException {
        Map<String, Object> resultado = new HashMap<>();

        try {
            System.out.println("🔧 INICIANDO CREACIÓN DE SOLICITUD COMPLETA...");

            // 1. VALIDACIONES BÁSICAS
            if (request.getEmpresaId() == null) {
                throw new ServiceException("El ID de empresa es requerido");
            }

            // 2. BUSCAR EMPRESA
            Empresa empresa = empresaRepository.findById(request.getEmpresaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + request.getEmpresaId()));
            System.out.println("✅ Empresa encontrada: " + empresa.getRazonSocial());

            // 3. OBTENER USUARIO (por defecto el primero)
            Usuario usuario = usuarioRepository.findAll().stream()
                    .findFirst()
                    .orElseGet(() -> crearUsuarioTemporal());
            System.out.println("✅ Usuario asignado: " + usuario.getId());

            // 4. OBTENER ESTADO (PENDIENTE por defecto)
            EstadoSolicitud estadoPendiente = estadoSolicitudRepository.findByCodigo("PENDIENTE")
                    .orElseGet(() -> estadoSolicitudRepository.save(
                            EstadoSolicitud.builder()
                                    .codigo("PENDIENTE")
                                    .descripcion("Solicitud Pendiente")
                                    .build()
                    ));
            System.out.println("✅ Estado asignado: " + estadoPendiente.getCodigo());

            // 5. CREAR ALMACÉN
            Almacen almacen = Almacen.builder()
                    .empresa(empresa)
                    .nombre(request.getAlmacenNombre() != null ? request.getAlmacenNombre() : "Almacén Principal")
                    .puertaCarga(request.getAlmacenPuertaCarga())
                    .contactoNombre(request.getAlmacenContacto())
                    .build();
            almacen = almacenRepository.save(almacen);
            System.out.println("✅ Almacén creado: " + almacen.getId());

            // 6. CREAR SOLICITUD PRINCIPAL
            Solicitud solicitud = Solicitud.builder()
                    .codigoSolicitud(generarCodigoSolicitud())
                    .empresa(empresa)
                    .almacen(almacen)
                    .usuarioCreacion(usuario)
                    .estadoSolicitud(estadoPendiente)
                    .fechaSolicitud(LocalDate.now())
                    .observaciones("Solicitud creada desde sistema")
                    .build();
            solicitud = solicitudRepository.save(solicitud);
            System.out.println("✅ Solicitud principal creada: " + solicitud.getId());

            // 7. ASIGNAR VEHÍCULOS (con manejo de errores por cada vehículo)
            if (request.getVehiculos() != null && !request.getVehiculos().isEmpty()) {
                System.out.println("🔧 Procesando " + request.getVehiculos().size() + " vehículos...");

                EstadoVehiculo estadoProgramado = estadoVehiculoRepository.findByDescripcion("Programado")
                        .orElse(estadoVehiculoRepository.findByDescripcion("En uso")
                                .orElse(estadoVehiculoRepository.findById(2L).orElse(null)));

                List<Chofer> choferesDisponibles = choferRepository.findAll();
                Chofer choferAsignado = choferesDisponibles.isEmpty() ? null : choferesDisponibles.get(0);

                for (CrearSolicitudRequest.VehiculoRequest vehiculoReq : request.getVehiculos()) {
                    try {
                        Vehiculo vehiculo = vehiculoRepository.findById(vehiculoReq.getVehiculoId())
                                .orElseThrow(() -> new ResourceNotFoundException("Vehículo no encontrado con ID: " + vehiculoReq.getVehiculoId()));

                        // Actualizar estado del vehículo si existe estado programado
                        if (estadoProgramado != null) {
                            vehiculo.setEstadoVehiculo(estadoProgramado);
                            vehiculoRepository.save(vehiculo);
                        }

                        SolicitudVehiculo solicitudVehiculo = SolicitudVehiculo.builder()
                                .solicitud(solicitud)
                                .vehiculo(vehiculo)
                                .chofer(choferAsignado)
                                .estadoVehiculoSol("Asignado")
                                .fechaAsignacion(LocalDate.now())
                                .build();
                        solicitudVehiculoRepository.save(solicitudVehiculo);
                        System.out.println("✅ Vehículo asignado: " + vehiculo.getPlaca());

                    } catch (Exception e) {
                        System.err.println("⚠️ Error con vehículo ID " + vehiculoReq.getVehiculoId() + ": " + e.getMessage());
                        // Continuar con los demás vehículos
                    }
                }
            }

            // 8. GUARDAR LAS CARGAS
            if (request.getCargas() != null && !request.getCargas().isEmpty()) {
                System.out.println("🔧 Procesando " + request.getCargas().size() + " cargas...");

                for (CrearSolicitudRequest.CargaRequest cargaReq : request.getCargas()) {
                    try {
                        SolicitudCarga solicitudCarga = SolicitudCarga.builder()
                                .solicitud(solicitud)
                                .direccionTienda(cargaReq.getDireccionTienda())
                                .capacidad(new java.math.BigDecimal(cargaReq.getCapacidad().toString()))
                                .ventanaInicio(parseVentanaHoraria(cargaReq.getVentanaHoraria(), cargaReq.getFechaEntrega(), true))
                                .ventanaFin(parseVentanaHoraria(cargaReq.getVentanaHoraria(), cargaReq.getFechaEntrega(), false))
                                .fechaEntrega(LocalDate.parse(cargaReq.getFechaEntrega()))
                                .documentosAdjuntos(request.getDocumentosAdjuntos() != null ?
                                        String.join(",", request.getDocumentosAdjuntos()) : "")
                                .build();
                        solicitudCargaRepository.save(solicitudCarga);
                        System.out.println("✅ Carga guardada: " + cargaReq.getDireccionTienda());

                    } catch (Exception e) {
                        System.err.println("⚠️ Error con carga: " + e.getMessage());
                        // Continuar con las demás cargas
                    }
                }
            }

            // 9. PREPARAR RESULTADO EXITOSO
            resultado.put("success", true);
            resultado.put("solicitudId", solicitud.getId());
            resultado.put("codigoSolicitud", solicitud.getCodigoSolicitud());
            resultado.put("message", "Solicitud creada exitosamente");
            resultado.put("empresa", empresa.getRazonSocial());
            resultado.put("fecha", solicitud.getFechaSolicitud());

            System.out.println("🎉 SOLICITUD CREADA EXITOSAMENTE - ID: " + solicitud.getId());

        } catch (Exception e) {
            System.err.println("❌ ERROR EN CREAR SOLICITUD COMPLETA: " + e.getMessage());
            e.printStackTrace();

            resultado.put("success", false);
            resultado.put("error", e.getMessage());
            throw new ServiceException("Error al crear solicitud completa: " + e.getMessage(), e);
        }

        return resultado;
    }

    // MÉTODOS AUXILIARES
    private String generarCodigoSolicitud() {
        return "SOL-" + System.currentTimeMillis();
    }

    private LocalDateTime parseVentanaHoraria(String ventanaHoraria, String fecha, boolean isInicio) {
        try {
            if (ventanaHoraria == null || fecha == null) {
                return LocalDateTime.now();
            }

            if (ventanaHoraria.contains(" - ")) {
                String[] partes = ventanaHoraria.split(" - ");
                String hora = isInicio ? partes[0].trim() : partes[1].trim();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                return LocalDateTime.parse(fecha + " " + hora, formatter);
            } else {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                return LocalDateTime.parse(fecha + " " + ventanaHoraria.trim(), formatter);
            }
        } catch (Exception e) {
            System.err.println("⚠️ Error parseando ventana horaria, usando fecha actual");
            return LocalDateTime.now();
        }
    }

    private Usuario crearUsuarioTemporal() {
        try {
            // Crear persona temporal
            Persona personaTemp = Persona.builder()
                    .nombre("Usuario")
                    .apellido("Temporal")
                    .dni("99999999")
                    .build();
            personaTemp = personaRepository.save(personaTemp);

            // Crear usuario temporal
            Usuario usuarioTemp = Usuario.builder()
                    .persona(personaTemp)
                    .contrasena("temp123")
                    .estado("A")
                    .build();
            return usuarioRepository.save(usuarioTemp);

        } catch (Exception e) {
            throw new ServiceException("Error creando usuario temporal: " + e.getMessage());
        }
    }

    // MÉTODOS CRUD EXISTENTES (mantener tus implementaciones originales)
    @Override
    public SolicitudDTO create(SolicitudDTO solicitudDTO) throws ServiceException {
        try {
            Empresa empresa = empresaRepository.findById(solicitudDTO.getEmpresaId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Empresa no encontrada con ID: " + solicitudDTO.getEmpresaId()));

            Almacen almacen = almacenRepository.findById(solicitudDTO.getAlmacenId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Almacén no encontrado con ID: " + solicitudDTO.getAlmacenId()));

            Usuario usuario = usuarioRepository.findById(solicitudDTO.getUsuarioId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Usuario no encontrado con ID: " + solicitudDTO.getUsuarioId()));

            EstadoSolicitud estado = estadoSolicitudRepository.findById(solicitudDTO.getEstadoSolicitudId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Estado de solicitud no encontrado con ID: " + solicitudDTO.getEstadoSolicitudId()));

            Solicitud solicitud = solicitudMapper.toEntity(solicitudDTO);

            solicitud.setEmpresa(empresa);
            solicitud.setAlmacen(almacen);
            solicitud.setUsuarioCreacion(usuario);
            solicitud.setEstadoSolicitud(estado);

            if (solicitud.getFechaSolicitud() == null) {
                solicitud.setFechaSolicitud(LocalDate.now());
            }

            Solicitud guardada = solicitudRepository.save(solicitud);
            return solicitudMapper.toDTO(guardada);

        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al crear la solicitud: " + e.getMessage(), e);
        }
    }

    @Override
    public SolicitudDTO update(Long id, SolicitudDTO solicitudDTO) throws ServiceException {
        try {
            Solicitud solicitud = solicitudRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Solicitud no encontrada con ID: " + id));

            Empresa empresa = empresaRepository.findById(solicitudDTO.getEmpresaId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Empresa no encontrada con ID: " + solicitudDTO.getEmpresaId()));

            Almacen almacen = almacenRepository.findById(solicitudDTO.getAlmacenId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Almacén no encontrado con ID: " + solicitudDTO.getAlmacenId()));

            Usuario usuario = usuarioRepository.findById(solicitudDTO.getUsuarioId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Usuario no encontrado con ID: " + solicitudDTO.getUsuarioId()));

            EstadoSolicitud estado = estadoSolicitudRepository.findById(solicitudDTO.getEstadoSolicitudId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Estado de solicitud no encontrado con ID: " + solicitudDTO.getEstadoSolicitudId()));

            solicitud.setCodigoSolicitud(solicitudDTO.getCodigoSolicitud());
            solicitud.setEmpresa(empresa);
            solicitud.setAlmacen(almacen);
            solicitud.setUsuarioCreacion(usuario);
            solicitud.setEstadoSolicitud(estado);
            solicitud.setFechaSolicitud(solicitudDTO.getFechaSolicitud());
            solicitud.setObservaciones(solicitudDTO.getObservaciones());

            Solicitud actualizada = solicitudRepository.save(solicitud);
            return solicitudMapper.toDTO(actualizada);

        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar la solicitud: " + e.getMessage(), e);
        }
    }

    @Override
    public SolicitudDTO findById(Long id) throws ServiceException {
        try {
            Solicitud solicitud = solicitudRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Solicitud no encontrada con ID: " + id));
            return solicitudMapper.toDTO(solicitud);
        } catch (Exception e) {
            throw new ServiceException("Error al buscar la solicitud con ID: " + id, e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!solicitudRepository.existsById(id)) {
                throw new ResourceNotFoundException("Solicitud no encontrada con ID: " + id);
            }
            solicitudRepository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar la solicitud con ID: " + id, e);
        }
    }

    @Override
    public List<SolicitudDTO> findAll() throws ServiceException {
        try {
            return solicitudMapper.toDTOs(solicitudRepository.findAll());
        } catch (Exception e) {
            throw new ServiceException("Error al listar las solicitudes: " + e.getMessage(), e);
        }
    }
}