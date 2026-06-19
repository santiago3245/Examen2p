package ec.edu.espe.usuarios.services;

import ec.edu.espe.usuarios.dto.ProductoDTO;

import java.util.List;
import java.util.UUID;

public interface ProductoService {
    List<ProductoDTO> getAllActiveProductos();
    List<ProductoDTO> getAllProductos();
    ProductoDTO getProductoById(UUID id);
    ProductoDTO createProducto(ProductoDTO dto);
    ProductoDTO updateProducto(UUID id, ProductoDTO dto);
    void deleteProducto(UUID id);
}
