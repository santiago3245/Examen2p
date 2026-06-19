package com.andesfin.service;

import com.andesfin.dto.ProductoDTO;
import com.andesfin.model.ProductoFinanciero;

import java.util.List;
import java.util.UUID;

public interface ProductoService {
    List<ProductoDTO> obtenerTodos();
    List<ProductoDTO> obtenerActivos();
    ProductoDTO obtenerPorId(UUID id);
    ProductoDTO crearProducto(ProductoFinanciero producto);
    ProductoDTO actualizarProducto(UUID id, ProductoFinanciero producto);
    void eliminarProducto(UUID id);
    ProductoFinanciero obtenerProductoEntity(UUID id);
}
