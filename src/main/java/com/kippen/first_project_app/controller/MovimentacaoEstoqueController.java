package com.kippen.first_project_app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kippen.first_project_app.ApiProduto.MovimentacaoEstoque;
import com.kippen.first_project_app.ApiProduto.MovimentacaoEstoque.TipoMovimentacao;
import com.kippen.first_project_app.dto.EstoqueResponseDTO;
import com.kippen.first_project_app.dto.MovimentacaoEstoqueResponseDTO;
import com.kippen.first_project_app.repository.MovimentacaoEstoqueRepository;
import com.kippen.first_project_app.service.MovimentacaoEstoqueService;

@RestController
@RequestMapping("/produtos")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class MovimentacaoEstoqueController {

    private final MovimentacaoEstoqueService movimentacaoEstoqueService;

    public MovimentacaoEstoqueController(MovimentacaoEstoqueService movimentacaoEstoqueService){
        this.movimentacaoEstoqueService = movimentacaoEstoqueService;
    }

    @PostMapping("/{codigo}/estoque/entrada")
    public ResponseEntity<String> entradaEstoque(@PathVariable int codigo, @RequestBody int quantidade){
        movimentacaoEstoqueService.registrarMovimentacao(codigo, quantidade, TipoMovimentacao.ENTRADA);
        return ResponseEntity.ok("Entrada de estoque realizada com sucesso!");
    }

    @PostMapping("/{codigo}/estoque/saida")
    public ResponseEntity<String> saidaEstoque(@PathVariable int codigo, @RequestBody int quantidade){
        movimentacaoEstoqueService.registrarMovimentacao(codigo, quantidade, TipoMovimentacao.SAIDA);
        return ResponseEntity.ok("Saida de estoque realizada com sucesso!");
    }

    @GetMapping("/{codigo}/estoque")
    public EstoqueResponseDTO consultarEstoque(@PathVariable int codigo){
        return movimentacaoEstoqueService.consultarEstoque(codigo);
    }

    @GetMapping("/{codigo}/movimentacao")
    public List<MovimentacaoEstoqueResponseDTO> consultarHistoricoMovimentacoes(@PathVariable int codigo){
        return movimentacaoEstoqueService.consultarHistorico(codigo);
    }
}
