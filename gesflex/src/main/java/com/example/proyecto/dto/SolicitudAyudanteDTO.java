package com.example.proyecto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class SolicitudAyudanteDTO {
    private Long id;
    private Long solicitudId;
    private Long ayudanteId;
}