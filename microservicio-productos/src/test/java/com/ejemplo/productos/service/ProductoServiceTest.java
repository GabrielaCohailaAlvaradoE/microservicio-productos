package com.ejemplo.productos.service;

import com.ejemplo.productos.model.Producto;
import com.ejemplo.productos.repository.ProductoRepository;
import java.math.BigDecimal;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

@SpringBootTest(classes = ProductoService.class)
class ProductoServiceTest {

    @Autowired
    private ProductoService productoService;

    @MockBean
    private ProductoRepository productoRepository;

    @Test
    void crearProductoDebeGuardarProducto() {
        Producto producto = new Producto();
        producto.setNombre("Laptop Dell Inspiron 15");
        producto.setDescripcion("Intel Core i5, 8GB RAM, 512GB SSD");
        producto.setPrecio(new BigDecimal("2350.00"));
        producto.setStock(10);
        producto.setActivo(true);

        when(productoRepository.save(producto)).thenReturn(producto);

        Producto resultado = productoService.crear(producto);

        assertEquals("Laptop Dell Inspiron 15", resultado.getNombre());
        assertEquals(new BigDecimal("2350.00"), resultado.getPrecio());
    }

    @Test
    void obtenerPorIdDebeRetornarProductoCuandoExiste() {
        Producto producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Mouse Logitech");
        producto.setPrecio(new BigDecimal("90.00"));
        producto.setStock(5);
        producto.setActivo(true);

        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));

        Producto resultado = productoService.obtenerPorId(1L);

        assertEquals(1L, resultado.getId());
        assertEquals("Mouse Logitech", resultado.getNombre());
    }
}
