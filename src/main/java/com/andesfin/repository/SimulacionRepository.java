package com.andesfin.repository;

import com.andesfin.model.Simulacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SimulacionRepository extends JpaRepository<Simulacion, UUID> {
    
    @Query("SELECT s FROM Simulacion s WHERE s.usuarioId = :usuarioId ORDER BY s.fechaSimulacion DESC")
    List<Simulacion> findByUsuarioId(@Param("usuarioId") UUID usuarioId);
}
