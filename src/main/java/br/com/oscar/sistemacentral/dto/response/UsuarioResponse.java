package br.com.oscar.sistemacentral.dto.response;

public class UsuarioResponse {
    private Long id;
    private String login;
    private boolean ativo;

    public UsuarioResponse(Long id, String login, boolean ativo) {
        this.id = id;
        this.login = login;
        this.ativo = ativo;
    }

    public Long getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public boolean isAtivo() {
        return ativo;
    }
}
