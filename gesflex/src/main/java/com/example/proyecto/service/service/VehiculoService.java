package com.example.proyecto.service.service;

import com.example.proyecto.dto.VehiculoDTO;
import com.example.proyecto.entity.Vehiculo;
import com.example.proyecto.service.base.GenericService;

import java.util.List;

public interface VehiculoService extends GenericService<Vehiculo, VehiculoDTO, Long> {

    // 🔹 NUEVO: solo vehículos disponibles
    List<VehiculoDTO> findDisponibles();

    // (findAll ya viene de GenericService, pero tu implementación debe hacerlo)
}
