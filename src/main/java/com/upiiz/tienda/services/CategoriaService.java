package com.upiiz.tienda.services;

import com.upiiz.tienda.models.Categoria;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoriaService {

    private List<Categoria> categorias = new ArrayList<>();
    private Long contador = 5L;

    public CategoriaService() {
        categorias.add(new Categoria(1L, "Deportes", "Artículos deportivos"));
        categorias.add(new Categoria(2L, "Bebidas", "Lista de bebidas"));
        categorias.add(new Categoria(3L, "Cultura", "Cultura"));
        categorias.add(new Categoria(4L, "Videojuegos", "Lista de Videojuegos"));
    }

    public List<Categoria> listar() {
        return categorias;
    }

    public Categoria buscarPorId(Long id) {
        return categorias.stream()
                .filter(c -> c.getIdCategoria().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void guardar(Categoria categoria) {
        categoria.setIdCategoria(contador++);
        categorias.add(categoria);
    }

    public void actualizar(Categoria categoria) {
        for (Categoria c : categorias) {
            if (c.getIdCategoria().equals(categoria.getIdCategoria())) {
                c.setNombreCategoria(categoria.getNombreCategoria());
                c.setDescripcionCategoria(categoria.getDescripcionCategoria());
            }
        }
    }

    public void eliminar(Long id) {
        categorias.removeIf(c -> c.getIdCategoria().equals(id));
    }
}