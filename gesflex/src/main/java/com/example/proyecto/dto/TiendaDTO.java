package com.example.proyecto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TiendaDTO {
    private Long id;
    private String nombre;
    private String ruc;
    private String direccion;
    private String telefono;
}