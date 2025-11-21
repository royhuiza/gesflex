package com.example.proyecto.repository;

import com.example.proyecto.entity.SolicitudVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudVehiculoRepository extends JpaRepository<SolicitudVehiculo, Long> {
}
