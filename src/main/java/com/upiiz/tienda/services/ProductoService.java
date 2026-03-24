package com.upiiz.tienda.services;

import com.upiiz.tienda.models.Producto;
import com.upiiz.tienda.models.Categoria;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {

    private List<Producto> productos = new ArrayList<>();
    private Long contador = 5L;

    private final CategoriaService categoriaService;

    public ProductoService(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
        productos.add(new Producto(1L, "Raqueta", 450, categoriaService.buscarPorId(1L)));
        productos.add(new Producto(2L, "Caminadora", 7500, categoriaService.buscarPorId(1L)));
        productos.add(new Producto(3L, "Coca-Cola", 25, categoriaService.buscarPorId(2L)));
        productos.add(new Producto(4L, "Cien Años de Soledad", 250, categoriaService.buscarPorId(3L)));
    }

    public List<Producto> listar() {
        return productos;
    }


    public Producto buscarPorId(Long id) {
        return productos.stream()
                .filter(p -> p.getIdProducto().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void guardar(Producto producto) {
        producto.setIdProducto(contador++);
        productos.add(producto);
    }

    public void actualizar(Producto producto) {
        for (Producto p : productos) {
            if (p.getIdProducto().equals(producto.getIdProducto())) {
                p.setNombreProducto(producto.getNombreProducto());
                p.setPrecioProducto(producto.getPrecioProducto());
                p.setCategoria(producto.getCategoria());
            }
        }
    }

    public void eliminar(Long id) {
        productos.removeIf(p -> p.getIdProducto().equals(id));
    }
}