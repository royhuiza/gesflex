package com.example.proyecto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ChoferDTO {
    private Long id;
    private Long personaId;
    private String licencia;
    private String categoria;
    private String activo; // 'A' / 'I'
}