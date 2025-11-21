package com.example.proyecto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EstadoVehiculoDTO {
    private Long id;
    private String descripcion; // Disponible, Programado, etc.
}
