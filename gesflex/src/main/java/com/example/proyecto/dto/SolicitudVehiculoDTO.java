package com.example.proyecto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class SolicitudVehiculoDTO {
    private Long id;
    private Long solicitudId;
    private Long vehiculoId;
    private Long choferId;
    private String estadoVehiculoSol; // Programado, En ruta, etc.
    private LocalDate fechaAsignacion;
}