package com.example.proyecto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AyudanteDTO {
    private Long id;
    private Long personaId;
    private String activo; // 'A' / 'I'
}