package ec.edu.espe.usuarios.repository;

import ec.edu.espe.usuarios.entity.ProductoFinanciero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProductoFinancieroRepository extends JpaRepository<ProductoFinanciero, UUID> {
    List<ProductoFinanciero> findByActivoTrue();
    Optional<ProductoFinanciero> findByNombreIgnoreCase(String nombre);
}
