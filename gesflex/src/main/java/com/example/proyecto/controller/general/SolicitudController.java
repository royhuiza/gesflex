package com.example.proyecto.controller.general;

import com.example.proyecto.dto.SolicitudDTO;
import com.example.proyecto.dto.request.CrearSolicitudRequest;
import com.example.proyecto.service.service.SolicitudService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/solicitudes")
@CrossOrigin(origins = "*")
public class SolicitudController {

    private final SolicitudService solicitudService;

    public SolicitudController(SolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    @PostMapping("/crear")
    public ResponseEntity<?> crearSolicitudCompleta(@RequestBody CrearSolicitudRequest request) {
        try {
            System.out.println("📥 RECIBIENDO SOLICITUD:");
            System.out.println("Empresa ID: " + request.getEmpresaId());
            System.out.println("Almacén: " + request.getAlmacenNombre());
            System.out.println("Vehículos: " + (request.getVehiculos() != null ? request.getVehiculos().size() : 0));
            System.out.println("Cargas: " + (request.getCargas() != null ? request.getCargas().size() : 0));
            System.out.println("Documentos: " + request.getDocumentosAdjuntos());

            Map<String, Object> resultado = solicitudService.crearSolicitudCompleta(request);

            if (Boolean.TRUE.equals(resultado.get("success"))) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);
                response.put("message", "Solicitud registrada correctamente");
                response.put("solicitudId", resultado.get("solicitudId"));
                response.put("codigoSolicitud", resultado.get("codigoSolicitud"));
                response.put("timestamp", LocalDateTime.now());

                return ResponseEntity.ok(response);
            } else {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("message", "Error al registrar la solicitud");
                errorResponse.put("error", resultado.get("error"));
                errorResponse.put("timestamp", LocalDateTime.now());

                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(errorResponse);
            }

        } catch (Exception e) {
            System.err.println("❌ ERROR AL REGISTRAR SOLICITUD:");
            e.printStackTrace();

            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Error al registrar la solicitud");
            errorResponse.put("error", e.getMessage());
            errorResponse.put("timestamp", LocalDateTime.now());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(errorResponse);
        }
    }

    // MÉTODOS CRUD EXISTENTES
    @PostMapping
    public ResponseEntity<SolicitudDTO> create(@RequestBody SolicitudDTO solicitudDTO) {
        try {
            SolicitudDTO nuevaSolicitud = solicitudService.create(solicitudDTO);
            return ResponseEntity.ok(nuevaSolicitud);
        } catch (ServiceException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<SolicitudDTO> update(@PathVariable Long id,
                                               @RequestBody SolicitudDTO solicitudDTO) {
        try {
            SolicitudDTO actualizada = solicitudService.update(id, solicitudDTO);
            return ResponseEntity.ok(actualizada);
        } catch (ServiceException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<SolicitudDTO>> findAll() {
        try {
            List<SolicitudDTO> solicitudes = solicitudService.findAll();
            return ResponseEntity.ok(solicitudes);
        } catch (ServiceException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitudDTO> findById(@PathVariable Long id) {
        try {
            SolicitudDTO solicitud = solicitudService.findById(id);
            return ResponseEntity.ok(solicitud);
        } catch (ServiceException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            solicitudService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (ServiceException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}