package com.ecommerce.productos;

import com.ecommerce.productos.model.Producto;
import com.ecommerce.productos.repository.ProductoRepository;
import com.ecommerce.productos.service.ProductoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoService productoService;

    private Producto productoMock;

    @BeforeEach
    void setUp() {
        productoMock = new Producto("Laptop Pro", "Alta potencia", new BigDecimal("999.99"), 10);
        productoMock.setId(1L);
    }

    @Test
    void obtenerTodos_debeRetornarListaProductos() {
        when(productoRepository.findAll()).thenReturn(Arrays.asList(productoMock));
        List<Producto> resultado = productoService.obtenerTodos();
        assertEquals(1, resultado.size());
        assertEquals("Laptop Pro", resultado.get(0).getNombre());
        verify(productoRepository, times(1)).findAll();
    }

    @Test
    void obtenerPorId_conIdValido_debeRetornarProducto() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoMock));
        Optional<Producto> resultado = productoService.obtenerPorId(1L);
        assertTrue(resultado.isPresent());
        assertEquals("Laptop Pro", resultado.get().getNombre());
    }

    @Test
    void obtenerPorId_conIdInvalido_debeRetornarVacio() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());
        Optional<Producto> resultado = productoService.obtenerPorId(99L);
        assertFalse(resultado.isPresent());
    }

    @Test
    void crear_conDatosValidos_debeGuardarProducto() {
        when(productoRepository.save(any(Producto.class))).thenReturn(productoMock);
        Producto resultado = productoService.crear(productoMock);
        assertNotNull(resultado);
        assertEquals("Laptop Pro", resultado.getNombre());
        verify(productoRepository, times(1)).save(any(Producto.class));
    }

    @Test
    void crear_conPrecioNegativo_debeLanzarExcepcion() {
        productoMock.setPrecio(new BigDecimal("-1.00"));
        assertThrows(IllegalArgumentException.class, () -> productoService.crear(productoMock));
        verify(productoRepository, never()).save(any());
    }

    @Test
    void crear_conStockNegativo_debeLanzarExcepcion() {
        productoMock.setStock(-5);
        assertThrows(IllegalArgumentException.class, () -> productoService.crear(productoMock));
    }

    @Test
    void eliminar_conIdExistente_debeEliminar() {
        when(productoRepository.existsById(1L)).thenReturn(true);
        doNothing().when(productoRepository).deleteById(1L);
        assertDoesNotThrow(() -> productoService.eliminar(1L));
        verify(productoRepository, times(1)).deleteById(1L);
    }

    @Test
    void eliminar_conIdInexistente_debeLanzarExcepcion() {
        when(productoRepository.existsById(99L)).thenReturn(false);
        assertThrows(RuntimeException.class, () -> productoService.eliminar(99L));
    }
}
