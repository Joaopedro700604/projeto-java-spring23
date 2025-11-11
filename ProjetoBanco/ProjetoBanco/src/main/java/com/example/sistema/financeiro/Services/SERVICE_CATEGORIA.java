package com.example.sistema.financeiro.Services;

import com.example.sistema.financeiro.DTO.DTO_Categoria;
import com.example.sistema.financeiro.Model.ContaBancaria.Categoria;
import com.example.sistema.financeiro.Repositorys.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

@Service
public class SERVICE_CATEGORIA {

    @Autowired
    private CategoriaRepository categoriaRepository;

    /**
     * Listar categorias paginadas
     */
    public ResponseEntity<Page<Categoria>> listar(int page, int size) {
        Page<Categoria> categorias = categoriaRepository.findAll(PageRequest.of(page - 1, size));
        return ResponseEntity.ok(categorias);
    }

    /**
     * Buscar categoria pelo ID
     */
    public ResponseEntity<Categoria> acharUnico(Long id) {
        Optional<Categoria> categoriaOpt = categoriaRepository.findById(id);
        return categoriaOpt.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Deletar categoria pelo ID
     */
    public ResponseEntity<Void> deletar(Long id) {
        if (!categoriaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        categoriaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Alterar categoria existente
     */
    public ResponseEntity<Categoria> alterar(Long id, DTO_Categoria dtoCategoria) {
        Optional<Categoria> categoriaOpt = categoriaRepository.findById(id);

        if (categoriaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Categoria c = categoriaOpt.get();

        // compara o conteúdo da string corretamente
        if (!c.getNome().equals(dtoCategoria.nome())) {
            c.setNome(dtoCategoria.nome());
        }

        Categoria categoriaAtualizada = categoriaRepository.save(c);
        return ResponseEntity.ok(categoriaAtualizada);
    }

    /**
     * Adicionar nova categoria
     */
    public ResponseEntity<Categoria> adicionar(DTO_Categoria dtoCategoria, UriComponentsBuilder uriBuilder) {
        Categoria novaCategoria = new Categoria(dtoCategoria);
        Categoria salva = categoriaRepository.save(novaCategoria);

        URI uri = uriBuilder.path("/categorias/{id}")
                .buildAndExpand(salva.getId())
                .toUri();

        return ResponseEntity.created(uri).body(salva);
    }
}
