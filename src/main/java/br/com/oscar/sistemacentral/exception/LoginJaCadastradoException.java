package br.com.oscar.sistemacentral.exception;

public class LoginJaCadastradoException extends RuntimeException{
        public LoginJaCadastradoException(String mensagem){
            super(mensagem);
        }
}
