package com.ejemplo.productos.service;

import com.ejemplo.productos.exception.ProductoNoEncontradoException;
import com.ejemplo.productos.model.Producto;
import com.ejemplo.productos.repository.ProductoRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Transactional(readOnly = true)
    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Page<Producto> obtenerPaginado(int page, int size, String sort) {
        return productoRepository.findAll(PageRequest.of(page, size, crearOrden(sort)));
    }

    @Transactional(readOnly = true)
    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNoEncontradoException(id));
    }

    public Producto crear(Producto p) {
        return productoRepository.save(p);
    }

    public Producto actualizar(Long id, Producto datos) {
        Producto producto = obtenerPorId(id);

        producto.setNombre(datos.getNombre());
        producto.setDescripcion(datos.getDescripcion());
        producto.setPrecio(datos.getPrecio());
        producto.setStock(datos.getStock());
        producto.setActivo(datos.getActivo());
        producto.setCategoria(datos.getCategoria());

        return productoRepository.save(producto);
    }

    public void eliminar(Long id) {
        Producto producto = obtenerPorId(id);
        productoRepository.delete(producto);
    }

    @Transactional(readOnly = true)
    public List<Producto> buscarPorNombre(String nombre) {
        return productoRepository.buscarPorTermino(nombre);
    }

    public Producto aplicarDescuento(Long id, BigDecimal porcentaje) {
        Producto producto = obtenerPorId(id);
        BigDecimal descuento = producto.getPrecio()
                .multiply(porcentaje)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        producto.setPrecio(producto.getPrecio().subtract(descuento));
        return productoRepository.save(producto);
    }

    private Sort crearOrden(String sort) {
        if (sort == null || sort.isBlank()) {
            return Sort.by(Sort.Direction.ASC, "id");
        }

        String[] partes = sort.split(",");
        String campo = partes[0];
        Sort.Direction direccion = Sort.Direction.ASC;

        if (partes.length > 1 && "desc".equalsIgnoreCase(partes[1])) {
            direccion = Sort.Direction.DESC;
        }

        return Sort.by(direccion, campo);
    }
}
