package br.com.oscar.sistemacentral.dto.response;

public class LoginResponse {
    private Long usuarioId;
    private String login;
    private Integer token;

    public LoginResponse(Long usuarioId, String login, Integer token) {
        this.usuarioId = usuarioId;
        this.login = login;
        this.token = token;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public Integer getToken() {
        return token;
    }

    public String getLogin() {
        return login;
    }
}
