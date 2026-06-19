package com.andesfin.repository;

import com.andesfin.model.ProductoFinanciero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProductoFinancieroRepository extends JpaRepository<ProductoFinanciero, UUID> {
    
    @Query("SELECT p FROM ProductoFinanciero p WHERE p.activo = true ORDER BY p.nombre ASC")
    List<ProductoFinanciero> findAllActivos();
}
