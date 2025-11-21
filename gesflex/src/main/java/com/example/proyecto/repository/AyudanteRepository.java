package com.example.proyecto.repository;

import com.example.proyecto.entity.Ayudante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AyudanteRepository extends JpaRepository<Ayudante, Long> {
}
