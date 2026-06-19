package ec.edu.espe.usuarios.services.impl;

import ec.edu.espe.usuarios.dto.ProductoDTO;
import ec.edu.espe.usuarios.entity.ProductoFinanciero;
import ec.edu.espe.usuarios.repository.ProductoFinancieroRepository;
import ec.edu.espe.usuarios.services.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoFinancieroRepository productoFinancieroRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProductoDTO> getAllActiveProductos() {
        return productoFinancieroRepository.findByActivoTrue().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoDTO> getAllProductos() {
        return productoFinancieroRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoDTO getProductoById(UUID id) {
        ProductoFinanciero product = productoFinancieroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto not found with ID: " + id));
        return convertToDTO(product);
    }

    @Override
    @Transactional
    public ProductoDTO createProducto(ProductoDTO dto) {
        if (productoFinancieroRepository.findByNombreIgnoreCase(dto.getNombre()).isPresent()) {
            throw new RuntimeException("Producto with name already exists: " + dto.getNombre());
        }
        ProductoFinanciero product = ProductoFinanciero.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .costo(dto.getCosto())
                .porcentajeRetorno(dto.getPorcentajeRetorno())
                .activo(dto.getActivo() != null ? dto.getActivo() : true)
                .build();
        return convertToDTO(productoFinancieroRepository.save(product));
    }

    @Override
    @Transactional
    public ProductoDTO updateProducto(UUID id, ProductoDTO dto) {
        ProductoFinanciero product = productoFinancieroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto not found with ID: " + id));

        productoFinancieroRepository.findByNombreIgnoreCase(dto.getNombre()).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new RuntimeException("Producto with name already exists: " + dto.getNombre());
            }
        });

        product.setNombre(dto.getNombre());
        product.setDescripcion(dto.getDescripcion());
        product.setCosto(dto.getCosto());
        product.setPorcentajeRetorno(dto.getPorcentajeRetorno());
        if (dto.getActivo() != null) {
            product.setActivo(dto.getActivo());
        }

        return convertToDTO(productoFinancieroRepository.save(product));
    }

    @Override
    @Transactional
    public void deleteProducto(UUID id) {
        if (!productoFinancieroRepository.existsById(id)) {
            throw new RuntimeException("Producto not found with ID: " + id);
        }
        productoFinancieroRepository.deleteById(id);
    }

    private ProductoDTO convertToDTO(ProductoFinanciero product) {
        return ProductoDTO.builder()
                .id(product.getId())
                .nombre(product.getNombre())
                .descripcion(product.getDescripcion())
                .costo(product.getCosto())
                .porcentajeRetorno(product.getPorcentajeRetorno())
                .activo(product.getActivo())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();
    }
}
