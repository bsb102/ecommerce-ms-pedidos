package com.ecommerce.productos.service;

import com.ecommerce.productos.model.Producto;
import com.ecommerce.productos.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

    public Producto crear(Producto producto) {
        if (producto.getPrecio() == null || producto.getPrecio().doubleValue() < 0)
            throw new IllegalArgumentException("El precio no puede ser negativo");
        if (producto.getStock() == null || producto.getStock() < 0)
            throw new IllegalArgumentException("El stock no puede ser negativo");
        return productoRepository.save(producto);
    }

    public Producto actualizar(Long id, Producto datos) {
        return productoRepository.findById(id).map(p -> {
            p.setNombre(datos.getNombre());
            p.setDescripcion(datos.getDescripcion());
            p.setPrecio(datos.getPrecio());
            p.setStock(datos.getStock());
            return productoRepository.save(p);
        }).orElseThrow(() -> new RuntimeException("Producto no encontrado: " + id));
    }

    public void eliminar(Long id) {
        if (!productoRepository.existsById(id))
            throw new RuntimeException("Producto no encontrado: " + id);
        productoRepository.deleteById(id);
    }

    public List<Producto> buscarPorNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Producto> obtenerDisponibles() {
        return productoRepository.findProductosDisponibles();
    }
}
