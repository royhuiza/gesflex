package com.example.proyecto.controller.general;

import com.example.proyecto.dto.VehiculoDTO;
import com.example.proyecto.service.service.VehiculoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/vehiculos")
@CrossOrigin(origins = "http://localhost:4200")
public class VehiculoController {

    private final VehiculoService vehiculoService;

    public VehiculoController(VehiculoService vehiculoService) {
        this.vehiculoService = vehiculoService;
    }

    // === LISTAR SOLO DISPONIBLES ===
    @GetMapping("/estado/disponible")
    public ResponseEntity<List<VehiculoDTO>> listarDisponibles() {
        System.out.println("📍 Buscando vehículos disponibles...");
        List<VehiculoDTO> disponibles = vehiculoService.findDisponibles();
        System.out.println("📍 Vehículos encontrados: " + disponibles.size());
        return ResponseEntity.ok(disponibles);
    }

    // === LISTAR TODOS ===
    @GetMapping
    public List<VehiculoDTO> findAll() throws ServiceException {
        return vehiculoService.findAll();
    }

    // === BUSCAR POR ID ===
    @GetMapping("/{id}")
    public VehiculoDTO findById(@PathVariable Long id) throws ServiceException {
        return vehiculoService.findById(id);
    }

    // === ELIMINAR ===
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) throws ServiceException {
        vehiculoService.deleteById(id);
    }
}
