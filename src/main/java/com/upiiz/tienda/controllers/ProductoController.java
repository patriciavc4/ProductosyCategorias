package com.upiiz.tienda.controllers;

import com.upiiz.tienda.models.Producto;
import com.upiiz.tienda.services.ProductoService;
import com.upiiz.tienda.services.CategoriaService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    private ProductoService productoService;
    private CategoriaService categoriaService;

    public ProductoController(ProductoService productoService, CategoriaService categoriaService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("productos", productoService.listar());
        return "listado-productos";
    }

    @GetMapping("/agregar")
    public String agregar(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("categorias", categoriaService.listar());
        return "formulario-agregar-producto";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Producto producto) {
        producto.setCategoria(
                categoriaService.buscarPorId(producto.getCategoria().getIdCategoria())
        );
        productoService.guardar(producto);
        return "redirect:/productos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("producto", productoService.buscarPorId(id));
        model.addAttribute("categorias", categoriaService.listar());
        return "formulario-actualizar-producto";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Producto producto) {
        producto.setCategoria(
                categoriaService.buscarPorId(producto.getCategoria().getIdCategoria())
        );
        productoService.actualizar(producto);
        return "redirect:/productos";
    }

    @GetMapping("/eliminar/{id}")
    public String mostrarEliminar(@PathVariable Long id, Model model) {
        model.addAttribute("producto", productoService.buscarPorId(id));
        model.addAttribute("categorias", categoriaService.listar());
        return "formulario-eliminar-producto";
    }

    @PostMapping("/eliminar")
    public String eliminar(@ModelAttribute Producto producto) {
        productoService.eliminar(producto.getIdProducto());
        return "redirect:/productos";
    }
}