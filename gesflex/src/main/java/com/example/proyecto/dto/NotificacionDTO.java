package com.example.proyecto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class NotificacionDTO {
    private Long id;
    private Long solicitudId;
    private LocalDate fechaEnvio;
    private String mensaje;
    private String tipoDestino; // CHOFER, AYUDANTE, SECRETARIA, USUARIO, etc.
}
