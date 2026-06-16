package com.ecommerce.productos.repository;

import com.ecommerce.productos.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    @Query("SELECT p FROM Producto p WHERE p.stock > 0")
    List<Producto> findProductosDisponibles();

    @Query(value = "CALL sp_reducir_stock(:productoId, :cantidad)", nativeQuery = true)
    void reducirStock(Long productoId, Integer cantidad);
}
