package com.andesfin.service.impl;

import com.andesfin.dto.ProductoDTO;
import com.andesfin.exception.ResourceNotFoundException;
import com.andesfin.model.ProductoFinanciero;
import com.andesfin.repository.ProductoFinancieroRepository;
import com.andesfin.service.ProductoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class ProductoServiceImpl implements ProductoService {

    private final ProductoFinancieroRepository productoRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProductoDTO> obtenerTodos() {
        log.debug("Obteniendo todos los productos");
        return productoRepository.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoDTO> obtenerActivos() {
        log.debug("Obteniendo productos activos");
        return productoRepository.findAllActivos().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoDTO obtenerPorId(UUID id) {
        log.debug("Obteniendo producto con id: {}", id);
        ProductoFinanciero producto = productoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("ProductoFinanciero", id.toString()));
        return convertToDTO(producto);
    }

    @Override
    public ProductoDTO crearProducto(ProductoFinanciero producto) {
        log.info("Creando nuevo producto: {}", producto.getNombre());
        ProductoFinanciero productoGuardado = productoRepository.save(producto);
        return convertToDTO(productoGuardado);
    }

    @Override
    public ProductoDTO actualizarProducto(UUID id, ProductoFinanciero productoActualizado) {
        log.info("Actualizando producto con id: {}", id);
        ProductoFinanciero producto = productoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("ProductoFinanciero", id.toString()));
        
        if (productoActualizado.getNombre() != null) {
            producto.setNombre(productoActualizado.getNombre());
        }
        if (productoActualizado.getDescripcion() != null) {
            producto.setDescripcion(productoActualizado.getDescripcion());
        }
        if (productoActualizado.getCosto() != null) {
            producto.setCosto(productoActualizado.getCosto());
        }
        if (productoActualizado.getPorcentajeRetorno() != null) {
            producto.setPorcentajeRetorno(productoActualizado.getPorcentajeRetorno());
        }
        if (productoActualizado.getActivo() != null) {
            producto.setActivo(productoActualizado.getActivo());
        }
        
        ProductoFinanciero productoGuardado = productoRepository.save(producto);
        return convertToDTO(productoGuardado);
    }

    @Override
    public void eliminarProducto(UUID id) {
        log.info("Eliminando producto con id: {}", id);
        if (!productoRepository.existsById(id)) {
            throw new ResourceNotFoundException("ProductoFinanciero", id.toString());
        }
        productoRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoFinanciero obtenerProductoEntity(UUID id) {
        log.debug("Obteniendo entidad ProductoFinanciero con id: {}", id);
        return productoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("ProductoFinanciero", id.toString()));
    }

    private ProductoDTO convertToDTO(ProductoFinanciero producto) {
        return ProductoDTO.builder()
            .id(producto.getId())
            .nombre(producto.getNombre())
            .descripcion(producto.getDescripcion())
            .costo(producto.getCosto())
            .porcentaje_retorno(producto.getPorcentajeRetorno())
            .activo(producto.getActivo())
            .build();
    }
}
