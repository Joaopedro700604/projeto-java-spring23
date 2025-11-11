package com.example.sistema.financeiro.Repositorys;

import com.example.sistema.financeiro.Model.ContaBancaria.Categoria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long>, PagingAndSortingRepository<Categoria, Long> {
    Page<Categoria> findAll(Pageable pageable);
}
