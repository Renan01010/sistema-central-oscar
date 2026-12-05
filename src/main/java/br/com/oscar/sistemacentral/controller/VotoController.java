package br.com.oscar.sistemacentral.controller;

import br.com.oscar.sistemacentral.dto.request.VotoRequest;
import br.com.oscar.sistemacentral.dto.response.ApiResponse;
import br.com.oscar.sistemacentral.service.VotoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/votos")
public class VotoController {
    private final VotoService votoService;

    public VotoController(VotoService votoService) {
        this.votoService = votoService;
    }

    // Escuta requisições POST em "/api/votos/votar"
    @PostMapping("/votar")
    public ResponseEntity<ApiResponse> votar(@RequestBody VotoRequest request) {
        // Repassa os dados pro Service validar o token e salvar o voto no banco (se der algum erro lá dentro, uma exceção barra antes de chegar na próxima linha)
        votoService.votar(request.getUsuarioId(), request.getValorToken(),
                request.getFilmeId(), request.getDiretorId());

        // Se passou pelo Service sem estourar erro, devolve status 200 (OK) com um JSON padronizado (ApiResponse) avisando que deu certo
        return ResponseEntity.ok(new ApiResponse(true, "Voto registrado com sucesso", null));
    }
}