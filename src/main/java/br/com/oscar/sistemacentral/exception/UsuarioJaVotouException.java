package br.com.oscar.sistemacentral.exception;

public class UsuarioJaVotouException extends RuntimeException{
    public UsuarioJaVotouException(String mensagem){
        super(mensagem);
    }
}
