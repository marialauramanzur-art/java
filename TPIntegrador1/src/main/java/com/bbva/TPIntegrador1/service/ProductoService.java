package com.bbva.TPIntegrador1.service;

import com.bbva.TPIntegrador1.model.Producto;
import java.util.List;
import java.util.Optional;

public interface ProductoService {
    Producto crearProducto(Producto producto);
    List<Producto> obtenerTodos();
    Optional<Producto> obtenerPorId(String id);
    Producto actualizarProducto(String id, Producto producto);
    void eliminarProducto(String id);
}

