package com.example.proyecto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class NotificacionDestinoDTO {
    private Long id;
    private Long notificacionId;
    private Long usuarioId;
    private Long choferId;
    private Long ayudanteId;
    private String estadoLectura; // PENDIENTE, LEIDO, etc.
    private LocalDate fechaLectura;
}
