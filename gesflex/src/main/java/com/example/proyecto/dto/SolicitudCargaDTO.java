package com.example.proyecto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class SolicitudCargaDTO {
    private Long id;
    private Long solicitudId;

    private String direccionTienda;
    private Double capacidad;               // Número con 2 decimales
    private LocalDateTime ventanaInicio;    // TIMESTAMP
    private LocalDateTime ventanaFin;       // TIMESTAMP
    private LocalDate fechaEntrega;         // DATE
    private String documentosAdjuntos;
}