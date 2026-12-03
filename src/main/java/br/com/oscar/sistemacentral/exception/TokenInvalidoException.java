package br.com.oscar.sistemacentral.exception;

public class TokenInvalidoException extends  RuntimeException{
    public TokenInvalidoException(String mensagem){
        super(mensagem);
    }
}
