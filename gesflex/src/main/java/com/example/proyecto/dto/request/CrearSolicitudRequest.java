package com.example.proyecto.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CrearSolicitudRequest {
    private Long empresaId;

    private String almacenNombre;
    private String almacenPuertaCarga;
    private String almacenContacto;

    private List<VehiculoRequest> vehiculos;
    private List<CargaRequest> cargas;
    private List<String> documentosAdjuntos;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class VehiculoRequest {
        private Long vehiculoId;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class CargaRequest {
        private String direccionTienda;
        private Double capacidad;
        private String ventanaHoraria;  // Ej: "10:00 - 12:00"
        private String fechaEntrega;    // Ej: "2024-01-15"
    }
}