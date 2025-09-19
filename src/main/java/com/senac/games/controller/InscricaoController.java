package com.senac.games.controller;

import com.senac.games.dto.request.InscricaoRequest;
import com.senac.games.dto.response.InscricaoResponse;
import com.senac.games.service.InscricaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/inscricao")
@Tag(name="Inscricao", description="API para gerenciamento de inscrições")
public class InscricaoController {

    private InscricaoService inscricaoService;

    public InscricaoController(InscricaoService inscricaoService) {
        this.inscricaoService = inscricaoService;
    }

    @GetMapping("/listar")
    @Operation(summary="Listar inscrições", description = "Endpoint para listar todas as inscrições")
    public ResponseEntity<List<InscricaoResponse>> listarInscricoes(){
        return ResponseEntity.ok(inscricaoService.listarInscricoes());
    }

    @PostMapping("/criar")
    @Operation(summary = "Criar nova inscrição", description = "Endpoint para criar um novo registro de inscrição")
    public ResponseEntity<InscricaoResponse> criarInscricao(
            @Valid @RequestBody InscricaoRequest inscricao){
        InscricaoResponse response = inscricaoService.criarInscricao(inscricao);
        if (response == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}