package com.example.proyecto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EstadoSolicitudDTO {
    private Long id;
    private String codigo;       // PENDIENTE, PROGRAMADA, EN_RUTA...
    private String descripcion;
}
