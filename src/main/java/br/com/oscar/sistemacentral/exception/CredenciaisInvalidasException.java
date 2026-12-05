package br.com.oscar.sistemacentral.exception;

// Exceção personalizada criada para representar especificamente o erro de login ou senha incorretos
// Herda de RuntimeException para que o Java não obrigue a colocar "throws" em todos os métodos que chamam ela
public class CredenciaisInvalidasException extends RuntimeException{
    public CredenciaisInvalidasException(String mensagen){
        // Repassa o texto do erro para a classe mãe (RuntimeException) guardar e exibir depois no log ou na resposta da API
        super(mensagen);
    }
}