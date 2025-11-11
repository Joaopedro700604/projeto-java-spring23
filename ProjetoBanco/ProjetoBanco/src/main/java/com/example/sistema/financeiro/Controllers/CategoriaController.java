package com.example.sistema.financeiro.Controllers;

import com.example.sistema.financeiro.DTO.DTO_Categoria;
import com.example.sistema.financeiro.Model.ContaBancaria.Categoria;
import com.example.sistema.financeiro.Services.SERVICE_CATEGORIA;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private SERVICE_CATEGORIA serviceCategoria;

    @GetMapping
    public ResponseEntity<Page<Categoria>> listar(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return serviceCategoria.listar(page, size);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categoria> acharUnico(@PathVariable Long id) {
        return serviceCategoria.acharUnico(id);
    }

    @PostMapping
    public ResponseEntity<Categoria> adicionar(@RequestBody @Valid DTO_Categoria dtoCategoria,
                                               UriComponentsBuilder uriBuilder) {
        return serviceCategoria.adicionar(dtoCategoria, uriBuilder);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Categoria> alterar(@PathVariable Long id,
                                             @RequestBody @Valid DTO_Categoria dtoCategoria) {
        return serviceCategoria.alterar(id, dtoCategoria);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        return serviceCategoria.deletar(id);
    }
}
