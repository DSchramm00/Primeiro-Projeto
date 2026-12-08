package com.kippen.first_project_app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kippen.first_project_app.ApiProduto.MovimentacaoEstoque;

public interface MovimentacaoEstoqueRepository extends JpaRepository<MovimentacaoEstoque, Long>{
    List<MovimentacaoEstoque> findByProdutoCodigo(int codigo);
}
