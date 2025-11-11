package com.example.sistema.financeiro.Controllers;

import com.example.sistema.financeiro.DTO.DTO_Lancamento;
import com.example.sistema.financeiro.Model.ContaBancaria.Lancamento;
import com.example.sistema.financeiro.Services.SERVICE_Lancamento;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;

@Transactional
@Tag(name = "Lançamentos", description = "Constrolador de Lançamentos")
@RestController
@RequestMapping("/Lancamento")
@SecurityRequirement(name = "bearer-key")
public class LancamentoController {
    @Autowired
    SERVICE_Lancamento serviceLancamento;


    @Operation(summary = "Posta Lançamentos no banco")
    @PostMapping
    public ResponseEntity<Lancamento> cadastrarLancamento(@RequestBody @Valid DTO_Lancamento lancamentoDTO) throws URISyntaxException {
            return ResponseEntity.created(new URI("/Lancamento")).body(serviceLancamento.adicionar(lancamentoDTO));
    }
    @Operation(summary = "Mostra uma lista personalizavel de lançamentos")
    @GetMapping
    public ResponseEntity<Page<DTO_Lancamento>> lisarLancamento(@RequestParam int page, @RequestParam int size){

        return ResponseEntity.ok(this.serviceLancamento.listAll(page, size));
    }
    @Operation(summary = "Mostra um único lançamento mapeado por id")
    @GetMapping("{id}")
    public ResponseEntity<Lancamento> acharUnico(@PathVariable Long id){
        return  serviceLancamento.acharUnico(id);
    }
    @PutMapping
    public ResponseEntity<Lancamento> editarLancamento(@RequestParam Long id, @RequestBody DTO_Lancamento lancamentoDTO){
        return serviceLancamento.alterar(id, lancamentoDTO);
    }
    @Operation(summary = "Deleta lançamento mapeado por id")
    @DeleteMapping
    public ResponseEntity<Lancamento> deletarLancamento(@RequestParam Long id) throws RuntimeException{
       serviceLancamento.deletar(id);
       return ResponseEntity.noContent().build();
    }
}
