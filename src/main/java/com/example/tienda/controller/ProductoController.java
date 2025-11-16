//pantillas para el manejo de http 
package com.example.tienda.controller;

import com.example.tienda.entity.Producto;
import com.example.tienda.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

//anotaciones de las clases, Controller con vistas html 
//RequestMapping definicon de la ruta principal 
@Controller
@RequestMapping("/productos")
public class ProductoController {

    //dependencias 
    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    //peticiones get desde /productos 
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("lista", service.findAll());
        model.addAttribute("vista", "productos/lista");
        model.addAttribute("fragmento", "contenidoLista");
        return "layout";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("titulo", "Crear producto");
        model.addAttribute("vista", "productos/formulario");
        model.addAttribute("fragmento", "contenidoNuevo");
        return "layout";
    }
    /*@GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("producto", service.findById(id));
        model.addAttribute("titulo", "Editar producto");
        model.addAttribute("contenido", "productos/formulario :: contenidoEditar");
        return "layout";
    }*/


    //peticiones post desde productos 
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Producto producto) {
        service.save(producto);
        return "redirect:/productos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/productos";
    }
}
