package br.senai.chamados.controller;

import br.senai.chamados.dto.CategoriaRequest;
import br.senai.chamados.dto.CategoriaResponse;
import br.senai.chamados.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @PostMapping
    public CategoriaResponse cadastrar(@RequestBody CategoriaRequest dto) {
        return categoriaService.cadastrar(dto);
    }

    @GetMapping
    public List<CategoriaResponse> listar() {
        return categoriaService.listar();
    }
}


