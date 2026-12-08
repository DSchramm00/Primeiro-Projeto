package com.kippen.first_project_app.dto;

import java.time.LocalDateTime;

import com.kippen.first_project_app.ApiProduto.MovimentacaoEstoque.TipoMovimentacao;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor 
public class MovimentacaoEstoqueResponseDTO {
    private Long id;
    private int codigoProduto;
    private String nomeProduto;
    private TipoMovimentacao tipo;
    private int quantidade;
    private LocalDateTime dataHora;
}
