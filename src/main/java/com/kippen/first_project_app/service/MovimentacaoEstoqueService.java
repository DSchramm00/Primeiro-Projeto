package com.kippen.first_project_app.service;


import java.lang.classfile.ClassFile.Option;
import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Service;

import com.kippen.first_project_app.ApiProduto.MovimentacaoEstoque.TipoMovimentacao;
import com.kippen.first_project_app.dto.EstoqueResponseDTO;
import com.kippen.first_project_app.exception.ProdutoNaoEncontradoException;
import com.kippen.first_project_app.ApiProduto.MovimentacaoEstoque;
import com.kippen.first_project_app.ApiProduto.Produto;
import com.kippen.first_project_app.repository.MovimentacaoEstoqueRepository;
import com.kippen.first_project_app.repository.ProdutoRepository;

import jakarta.transaction.Transactional;

@Service 
public class MovimentacaoEstoqueService {

    private final MovimentacaoEstoqueRepository movimentacaoEstoqueRepository;
    private final ProdutoRepository produtoRepository;
    
    public MovimentacaoEstoqueService(MovimentacaoEstoqueRepository movimentacaoEstoqueRepository, ProdutoRepository produtoRepository){
        this.movimentacaoEstoqueRepository = movimentacaoEstoqueRepository;
        this.produtoRepository = produtoRepository;
    }

    @Transactional 
    public void registrarMovimentacao(int codigo, int quantidade, TipoMovimentacao tipo){
        Optional<Produto> resultado = produtoRepository.findByCodigo(codigo);

        if (resultado.isEmpty()) {
            throw new ProdutoNaoEncontradoException("Produto não encontrado!");
        }

        if (resultado.isPresent()) {
            Produto resposta = resultado.get();
            if (quantidade <= 0) {
                throw new IllegalArgumentException("Quantidade inválida! Digite um valor maior que 0");
            }
            if (tipo == TipoMovimentacao.ENTRADA) {
                resposta.setQuantidadeEstoque(resposta.getQuantidadeEstoque() + quantidade);
            }
            if (tipo == TipoMovimentacao.SAIDA) {
                if (quantidade > resposta.getQuantidadeEstoque()) {
                    throw new IllegalArgumentException("Estoque insuficiente!");
                }
                resposta.setQuantidadeEstoque(resposta.getQuantidadeEstoque() - quantidade);
            }

            MovimentacaoEstoque movimentacaoEstoque = new MovimentacaoEstoque();
            movimentacaoEstoque.setProduto(resposta);
            movimentacaoEstoque.setQuantidade(quantidade);
            movimentacaoEstoque.setTipo(tipo);
    
        produtoRepository.save(resposta);
        movimentacaoEstoqueRepository.save(movimentacaoEstoque);
        }
    }

    public EstoqueResponseDTO consultarEstoque(int codigo){
        Optional<Produto> resposta = produtoRepository.findByCodigo(codigo);
        if (resposta.isEmpty()) {
            throw new ProdutoNaoEncontradoException("Produto não encontrado!");
        }
        return new EstoqueResponseDTO(resposta.get().getQuantidadeEstoque());
    }
}
