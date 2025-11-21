package com.example.proyecto.repository;

import com.example.proyecto.entity.SolicitudCarga;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudCargaRepository extends JpaRepository<SolicitudCarga, Long> {
}
