package br.com.oscar.sistemacentral.exception;
//
public class CredenciaisInvalidasException extends RuntimeException{
    public CredenciaisInvalidasException(String mensagen){
        super(mensagen);
    }
}
