package com.example.proyecto.repository;

import com.example.proyecto.entity.NotificacionDestino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificacionDestinoRepository extends JpaRepository<NotificacionDestino, Long> {
}
