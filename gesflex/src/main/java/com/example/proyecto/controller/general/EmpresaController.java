package com.example.proyecto.controller.general;

import com.example.proyecto.dto.EmpresaDTO;
import com.example.proyecto.service.service.EmpresaService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/empresas")
@CrossOrigin(origins = "*")
public class EmpresaController {

    private final EmpresaService empresaService;

    public EmpresaController(EmpresaService empresaService) {
        this.empresaService = empresaService;
    }

    @GetMapping
    public ResponseEntity<List<EmpresaDTO>> findAll() throws ServiceException {
        return ResponseEntity.ok(empresaService.findAll());
    }

    // 🔹 NUEVO ENDPOINT: BUSCAR POR RUC
    @GetMapping("/ruc/{ruc}")
    public ResponseEntity<EmpresaDTO> findByRuc(@PathVariable String ruc) {
        EmpresaDTO dto = empresaService.findByRuc(ruc);
        return ResponseEntity.ok(dto);
    }
}
