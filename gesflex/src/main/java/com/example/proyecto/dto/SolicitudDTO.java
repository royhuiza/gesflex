package com.example.proyecto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SolicitudDTO {

    private Long id;
    private String codigoSolicitud;

    // FK
    private Long empresaId;
    private Long almacenId;
    private Long usuarioId;          // IDUSUARIO_CREACION
    private Long estadoSolicitudId;

    private LocalDate fechaSolicitud;
    private String observaciones;
}
