package br.com.oscar.sistemacentral.dto.response;

// DTO que o servidor devolve pro app Android depois que o login dá certo (leva só o essencial e esconde a senha)
public class LoginResponse {
    private Long usuarioId;
    private String login;
    private Integer token;

    // Construtor usado lá no AuthController pra montar o pacote de resposta na hora de devolver
    public LoginResponse(Long usuarioId, String login, Integer token) {
        this.usuarioId = usuarioId;
        this.login = login;
        this.token = token;
    }

    // Só tem getters (sem setters) porque esse objeto nasce pronto no servidor apenas para o Spring converter em JSON na saída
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