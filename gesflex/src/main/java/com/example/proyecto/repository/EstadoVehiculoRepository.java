package com.example.proyecto.repository;

import com.example.proyecto.entity.EstadoVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EstadoVehiculoRepository extends JpaRepository<EstadoVehiculo, Long> {
    Optional<EstadoVehiculo> findByDescripcion(String descripcion);
}