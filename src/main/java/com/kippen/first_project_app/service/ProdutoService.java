package com.kippen.first_project_app.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.kippen.first_project_app.ApiProduto.MovimentacaoEstoque;
import com.kippen.first_project_app.ApiProduto.Produto;
import com.kippen.first_project_app.ApiProduto.MovimentacaoEstoque.TipoMovimentacao;
import com.kippen.first_project_app.dto.ProdutoRequestDTO;
import com.kippen.first_project_app.exception.CodigoDuplicadoException;
import com.kippen.first_project_app.repository.MovimentacaoEstoqueRepository;
import com.kippen.first_project_app.repository.ProdutoRepository;

import jakarta.transaction.Transactional;

@Service 
public class ProdutoService {
    
    private final ProdutoRepository produtoRepository;
    private final MovimentacaoEstoqueService movimentacaoEstoqueService;
    private final MovimentacaoEstoqueRepository movimentacaoEstoqueRepository;

    public ProdutoService(ProdutoRepository produtoRepository, MovimentacaoEstoqueService movimentacaoEstoqueService, MovimentacaoEstoqueRepository movimentacaoEstoqueRepository){
        this.produtoRepository = produtoRepository;
        this.movimentacaoEstoqueService = movimentacaoEstoqueService;
        this.movimentacaoEstoqueRepository = movimentacaoEstoqueRepository;
    }
    
    @Transactional 
    public Produto criarProduto(Produto produto) {
        if (produtoRepository.existsByCodigo(produto.getCodigo())) {
            throw new CodigoDuplicadoException("Código já cadastrado!");
        }
        int qtdEstoqueSalvo = produto.getQuantidadeEstoque();
        produto.setQuantidadeEstoque(0);
        Produto produtoSalvo = produtoRepository.save(produto);
        if (qtdEstoqueSalvo > 0) {
            movimentacaoEstoqueService.registrarMovimentacao(produto.getCodigo(), qtdEstoqueSalvo, TipoMovimentacao.ENTRADA);
        }
        return produtoSalvo;
    }

    @Transactional 
    public List<Produto> criarProdutoLote(List<ProdutoRequestDTO> produtos) {
        List<MovimentacaoEstoque> movimentacaoLote = new ArrayList<>();
        List<Produto> lote = new ArrayList<>();
        Set<Integer> codigos = new HashSet<>();
        for (ProdutoRequestDTO produto : produtos) {
            Produto produtoLote = new Produto(
                produto.getNome(),
                produto.getValor(),
                produto.getCodigo(),
                produto.getQuantidadeEstoque()
            );
            if (produtoRepository.existsByCodigo(produto.getCodigo())) {
                 throw new CodigoDuplicadoException("O código inserido ja existe!");
            }

            if (!codigos.contains(produto.getCodigo())){
                codigos.add(produto.getCodigo());
            } else {
                throw new CodigoDuplicadoException("O código inserido ja existe!");
            }

            int qtdEstoqueSalvo = produtoLote.getQuantidadeEstoque();

            produtoLote.setQuantidadeEstoque(0);

            MovimentacaoEstoque movimentacaoEstoqueLote = new MovimentacaoEstoque(
                produtoLote,
                qtdEstoqueSalvo,
                TipoMovimentacao.ENTRADA
            );

            movimentacaoLote.add(movimentacaoEstoqueLote);
            lote.add(produtoLote);
        }

        List<Produto> produtosLoteSalvos = produtoRepository.saveAll(lote);
        
        for (MovimentacaoEstoque movimentacaoLoteUnica : movimentacaoLote) {
            if (movimentacaoLoteUnica.getQuantidade() > 0) {
                movimentacaoEstoqueService.registrarMovimentacao(movimentacaoLoteUnica.getProduto().getCodigo(), movimentacaoLoteUnica.getQuantidade(), movimentacaoLoteUnica.getTipo());
            }
        }
        return produtosLoteSalvos;
    }

    public Page<Produto> listarProdutos(int page, int size, String sort) {
        
        Sort.Direction direcao;

        if (sort.equals("asc")){
            direcao = Sort.Direction.ASC;
        } else if (sort.equals("desc")) {
            direcao = Sort.Direction.DESC;
        } else {
            throw new IllegalArgumentException("Ordenação inválida. Utilize 'asc' ou 'desc'.");
        }

        Pageable paginacao = PageRequest.of(page, size, Sort.by(direcao, "valor"));

        return produtoRepository.findAll(paginacao);
    }

    public Optional<Produto> buscarProduto(int codigo) {
        return produtoRepository.findByCodigo(codigo);
    }

    @Transactional
    public Boolean deletarProduto(int codigo) {
        if (!produtoRepository.existsByCodigo(codigo)) {
            return false;
        }

        produtoRepository.deleteByCodigo(codigo);
        return true;
    }

    public Optional<Produto> atualizarProduto(Produto produtoAtualizado, int codigo) {
        return produtoRepository.findByCodigo(codigo)
    
        .map(produto -> {
            Optional<Produto> produtoExistente = produtoRepository.findByCodigo(produtoAtualizado.getCodigo());
            if (produtoExistente.isPresent() && !produtoExistente.get().getId().equals(produto.getId())){
                throw new CodigoDuplicadoException("O código inserido ja está cadastrado!");
            }
            produto.setNome(produtoAtualizado.getNome());
            produto.setValor(produtoAtualizado.getValor());
            produto.setCodigo(produtoAtualizado.getCodigo());

            return produtoRepository.save(produto);
        });
    }

}
