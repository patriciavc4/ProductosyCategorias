package com.upiiz.tienda.controllers;

import com.upiiz.tienda.models.Categoria;
import com.upiiz.tienda.services.CategoriaService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    private CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("categorias", categoriaService.listar());
        return "listado-categorias";
    }

    @GetMapping("/agregar")
    public String agregar(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "formulario-agregar-categoria";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Categoria categoria) {
        categoriaService.guardar(categoria);
        return "redirect:/categorias";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("categoria", categoriaService.buscarPorId(id));
        return "formulario-actualizar-categoria";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Categoria categoria) {
        categoriaService.actualizar(categoria);
        return "redirect:/categorias";
    }

    @GetMapping("/eliminar/{id}")
    public String mostrarEliminar(@PathVariable Long id, Model model) {
        model.addAttribute("categoria", categoriaService.buscarPorId(id));
        return "formulario-eliminar-categoria";
    }

    @PostMapping("/eliminar")
    public String eliminar(@ModelAttribute Categoria categoria) {
        categoriaService.eliminar(categoria.getIdCategoria());
        return "redirect:/categorias";
    }
}