package br.com.oscar.sistemacentral.exception;

// Exceção personalizada disparada quando o sistema detecta no banco que esse usuário já registrou um voto anteriormente
public class UsuarioJaVotouException extends RuntimeException{
    public UsuarioJaVotouException(String mensagem){
        // Repassa a mensagem de aviso para o RuntimeException guardar e o GlobalExceptionHandler devolver pro app
        super(mensagem);
    }
}