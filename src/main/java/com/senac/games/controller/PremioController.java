package com.senac.games.controller;

import com.senac.games.dto.request.PremioDTORequest;
import com.senac.games.dto.request.PremioDTOUpdateRequest;
import com.senac.games.dto.response.PremioDTOResponse;
import com.senac.games.dto.response.PremioDTOUpdateResponse;
import com.senac.games.entity.Premio;
import com.senac.games.service.PremioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/premio")
@Tag(name="Premio", description="API para gerenciamento de premios")
public class PremioController {

    private PremioService premioService;

    public PremioController(PremioService premioService) {
        this.premioService = premioService;
    }

    @GetMapping("/listar")
    @Operation(summary="Listar premios", description = "Endpoint para listar todos os premios")
    public ResponseEntity<List<Premio>> listarPremios(){
        return ResponseEntity.ok(premioService.listarPremios());
    }

    @GetMapping("listar/{id}")
    @Operation(summary = "Listar prêmio pelo id", description = "Endpoint para obter prêmio pelo id")
    public ResponseEntity<Premio> listarPorPremioId(@PathVariable("id") Integer id){
        Premio premio = premioService.listarPorPremioId(id);
        if(premio == null) {
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok(premio);
        }
    }

    @PostMapping("/criar")
    @Operation(summary = "Criar novo prêmio", description = "Endpoint para criar um novo registro de prêmio")
    public ResponseEntity<PremioDTOResponse> criarPremio(
            @Valid @RequestBody PremioDTORequest premio){
        return ResponseEntity.status(HttpStatus.CREATED).body(premioService.criarPremio(premio));
    }

    @PutMapping("/atualizar/{id}")
    @Operation(summary = "Atualizar todos dados do prêmio", description = "Endpoint para atualizar o registro de prêmio")
    public ResponseEntity<PremioDTOResponse> atualizarPremio(
            @PathVariable("id") Integer id,
            @RequestBody PremioDTORequest request){
        return ResponseEntity.ok(premioService.atualizarPremio(id, request));
    }

    @PatchMapping("/atualizarStatus/{id}")
    @Operation(summary = "Atualizar campo status do prêmio", description = "Endpoint para atualizar o status do prêmio")
    public ResponseEntity<PremioDTOUpdateResponse> atualizarStatusPremio(
            @PathVariable("id") Integer id,
            @RequestBody PremioDTOUpdateRequest request){
        return  ResponseEntity.ok(premioService.atualizarStatusPremio(id, request));
    }

    @DeleteMapping("/apagar/{id}")
    @Operation(summary = "Apagar registro de prêmio", description = "Endpoint para apagar um prêmio pelo id")
    public  ResponseEntity apagarPremio(@PathVariable("id") Integer id){
        premioService.apagarPremio(id);
        return ResponseEntity.noContent().build();
    }
}