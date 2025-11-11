package com.example.sistema.financeiro.DTO;

import com.example.sistema.financeiro.Model.ContaBancaria.Categoria;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DTO_Categoria(
        Long codigo,
        @NotBlank
        @NotNull
        String nome
) {
        public DTO_Categoria(Categoria categoria){
                this(categoria.getId(), categoria.getNome());
        }
}
