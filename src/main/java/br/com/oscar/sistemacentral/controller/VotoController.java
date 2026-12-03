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

    @PostMapping("/votar")
    public ResponseEntity<ApiResponse> votar(@RequestBody VotoRequest request) {
        votoService.votar(request.getUsuarioId(), request.getValorToken(),
                request.getFilmeId(), request.getDiretorId());
        return ResponseEntity.ok(new ApiResponse(true, "Voto registrado com sucesso", null));
    }
}