package com.example.proyecto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AlmacenDTO {
    private Long id;
    private Long empresaId;
    private String nombre;
    private String puertaCarga;
    private String contactoNombre;
    private String contactoTelefono;
    private String direccion;
}