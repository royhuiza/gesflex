package com.example.proyecto.controller.general;

import com.example.proyecto.dto.AlmacenDTO;
import com.example.proyecto.service.service.AlmacenService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/almacenes")
public class AlmacenController {

    private final AlmacenService almacenService;

    public AlmacenController(AlmacenService almacenService) {
        this.almacenService = almacenService;
    }

    @PostMapping
    public ResponseEntity<AlmacenDTO> create(@RequestBody AlmacenDTO almacenDTO) {
        try {
            AlmacenDTO nuevo = almacenService.create(almacenDTO);
            return ResponseEntity.ok(nuevo);
        } catch (ServiceException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<AlmacenDTO>> findAll() {
        try {
            List<AlmacenDTO> almacenes = almacenService.findAll();
            return ResponseEntity.ok(almacenes);
        } catch (ServiceException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlmacenDTO> findById(@PathVariable Long id) {
        try {
            AlmacenDTO almacen = almacenService.findById(id);
            return ResponseEntity.ok(almacen);
        } catch (ServiceException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            almacenService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (ServiceException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}

