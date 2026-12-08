package com.kippen.first_project_app.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.Getter;

@Getter
@JsonPropertyOrder({"nome", "valor", "codigo", "quantidadeEstoque"})
public class ProdutoResponseDTO {

    private String nome;
    private double valor;
    private int codigo;
    private int quantidadeEstoque;

    public ProdutoResponseDTO(String nome, double valor, int codigo, int quantidadeEstoque) {
        this.nome = nome;
        this.valor = valor;
        this.codigo = codigo;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public ProdutoResponseDTO(String nome, double valor, int codigo) {
        this.nome = nome;
        this.valor = valor;
        this.codigo = codigo;
    } 
}