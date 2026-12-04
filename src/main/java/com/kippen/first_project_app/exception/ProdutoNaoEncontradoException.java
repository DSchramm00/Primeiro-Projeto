package com.kippen.first_project_app.exception;

public class ProdutoNaoEncontradoException extends RuntimeException{
    public ProdutoNaoEncontradoException(String mensagem){
        super(mensagem);
    }
}
