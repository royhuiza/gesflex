package com.example.proyecto.service.service;

import com.example.proyecto.dto.SolicitudDTO;
import com.example.proyecto.dto.request.CrearSolicitudRequest;
import com.example.proyecto.entity.Solicitud;
import com.example.proyecto.service.base.GenericService;
import org.hibernate.service.spi.ServiceException;

import java.util.Map;

public interface SolicitudService extends GenericService<Solicitud, SolicitudDTO, Long> {

    // 🔹 CAMBIAR void por Map<String, Object>
    Map<String, Object> crearSolicitudCompleta(CrearSolicitudRequest request) throws ServiceException;
}