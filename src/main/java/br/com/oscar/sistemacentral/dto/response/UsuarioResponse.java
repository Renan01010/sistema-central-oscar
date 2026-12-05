package br.com.oscar.sistemacentral.dto.response;

// DTO que o servidor devolve logo após cadastrar um usuário (mostra os dados seguros e esconde a senha criptografada)
public class UsuarioResponse {
    private Long id;
    private String login;
    private boolean ativo;

    // Construtor chamado lá no Service para montar o pacote de resposta depois que o usuário já foi salvo no banco
    public UsuarioResponse(Long id, String login, boolean ativo) {
        this.id = id;
        this.login = login;
        this.ativo = ativo;
    }

    // Só tem getters (sem setters) porque esse objeto nasce pronto no servidor apenas para o Spring converter em JSON na saída
    public Long getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    // No padrão Java, getter de boolean começa com "is" em vez de "get"
    public boolean isAtivo() {
        return ativo;
    }
}