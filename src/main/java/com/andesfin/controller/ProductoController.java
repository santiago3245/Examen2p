package com.andesfin.controller;

import com.andesfin.dto.ProductoDTO;
import com.andesfin.model.ProductoFinanciero;
import com.andesfin.service.ProductoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @GetMapping
    public ResponseEntity<List<ProductoDTO>> obtenerActivos() {
        log.info("GET /productos - Obteniendo todos los productos activos");
        List<ProductoDTO> productos = productoService.obtenerActivos();
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/todos")
    public ResponseEntity<List<ProductoDTO>> obtenerTodos() {
        log.info("GET /productos/todos - Obteniendo todos los productos");
        List<ProductoDTO> productos = productoService.obtenerTodos();
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> obtenerPorId(@PathVariable UUID id) {
        log.info("GET /productos/{} - Obteniendo producto por id", id);
        ProductoDTO producto = productoService.obtenerPorId(id);
        return ResponseEntity.ok(producto);
    }

    @PostMapping
    public ResponseEntity<ProductoDTO> crearProducto(@RequestBody ProductoFinanciero producto) {
        log.info("POST /productos - Creando nuevo producto");
        ProductoDTO productoCreado = productoService.crearProducto(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(productoCreado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> actualizarProducto(
            @PathVariable UUID id,
            @RequestBody ProductoFinanciero producto) {
        log.info("PUT /productos/{} - Actualizando producto", id);
        ProductoDTO productoActualizado = productoService.actualizarProducto(id, producto);
        return ResponseEntity.ok(productoActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable UUID id) {
        log.info("DELETE /productos/{} - Eliminando producto", id);
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
}
