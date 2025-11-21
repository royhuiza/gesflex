package com.example.proyecto.repository;

import com.example.proyecto.entity.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {

    // Método original - buscar por descripción del estado
    List<Vehiculo> findByEstadoVehiculo_Descripcion(String descripcion);

    // 🔹 NUEVO: Buscar por ID del estado
    List<Vehiculo> findByEstadoVehiculo_Id(Long estadoId);

    // 🔹 NUEVO: Buscar ignorando mayúsculas/minúsculas
    @Query("SELECT v FROM Vehiculo v WHERE UPPER(v.estadoVehiculo.descripcion) = UPPER(:descripcion)")
    List<Vehiculo> findByEstadoVehiculoDescripcionIgnoreCase(@Param("descripcion") String descripcion);

    // 🔹 NUEVO: Buscar vehículos disponibles (múltiples criterios)
    @Query("SELECT v FROM Vehiculo v WHERE UPPER(v.estadoVehiculo.descripcion) LIKE UPPER('%disponible%') OR " +
            "UPPER(v.estadoVehiculo.descripcion) LIKE UPPER('%activo%') OR " +
            "UPPER(v.estadoVehiculo.descripcion) LIKE UPPER('%libre%')")
    List<Vehiculo> findVehiculosDisponibles();
}