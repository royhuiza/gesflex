package com.example.proyecto.repository;

import com.example.proyecto.entity.SolicitudAyudante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudAyudanteRepository extends JpaRepository<SolicitudAyudante, Long> {
}
