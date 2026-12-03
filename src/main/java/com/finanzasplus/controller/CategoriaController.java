
package com.finanzasplus.controller;

import com.finanzasplus.modelo.Categoria;
import com.finanzasplus.repository.CategoriaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaRepository categoriaRepository;

    public CategoriaController(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    // Consultar categorías
    @GetMapping
    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    // Registrar una categoría
    @PostMapping
    public Categoria registrar(@RequestBody Categoria categoria) {
        return categoriaRepository.save(categoria);
    }
}

