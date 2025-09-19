package com.senac.games.controller;

import com.senac.games.dto.request.PatrocinadorDTORequest;
import com.senac.games.dto.request.PatrocinadorDTOUpdateRequest;
import com.senac.games.dto.response.PatrocinadorDTOResponse;
import com.senac.games.dto.response.PatrocinadorDTOUpdateResponse;
import com.senac.games.entity.Patrocinador;
import com.senac.games.service.PatrocinadorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/patrocinador")
@Tag(name="Patrocinador", description="API para gerenciamento de patrocinadores")
public class PatrocinadorController {

    private PatrocinadorService patrocinadorService;

    public PatrocinadorController(PatrocinadorService patrocinadorService) {
        this.patrocinadorService = patrocinadorService;
    }

    @GetMapping("/listar")
    @Operation(summary="Listar patrocinadores", description = "Endpoint para listar todos os patrocinadores")
    public ResponseEntity<List<Patrocinador>> listarPatrocinadores(){
        return ResponseEntity.ok(patrocinadorService.listarPatrocinadores());
    }

    @GetMapping("listar/{id}")
    @Operation(summary = "Listar patrocinador pelo id", description = "Endpoint para obter patrocinador pelo id")
    public ResponseEntity<Patrocinador> listarPorPatrocinadorId(@PathVariable("id") Integer id){
        Patrocinador patrocinador = patrocinadorService.listarPorPatrocinadorId(id);
        if(patrocinador == null) {
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok(patrocinador);
        }
    }

    @PostMapping("/criar")
    @Operation(summary = "Criar novo patrocinador", description = "Endpoint para criar um novo registro de patrocinador")
    public ResponseEntity<PatrocinadorDTOResponse> criarPatrocinador(
            @Valid @RequestBody PatrocinadorDTORequest patrocinador){
        return ResponseEntity.status(HttpStatus.CREATED).body(patrocinadorService.criarPatrocinador(patrocinador));
    }

    @PutMapping("/atualizar/{id}")
    @Operation(summary = "Atualizar todos dados do patrocinador", description = "Endpoint para atualizar o registro de patrocinador")
    public ResponseEntity<PatrocinadorDTOResponse> atualizarPatrocinador(
            @PathVariable("id") Integer id,
            @RequestBody PatrocinadorDTORequest request){
        return ResponseEntity.ok(patrocinadorService.atualizarPatrocinador(id, request));
    }

    @PatchMapping("/atualizarStatus/{id}")
    @Operation(summary = "Atualizar campo status do patrocinador", description = "Endpoint para atualizar o status do patrocinador")
    public ResponseEntity<PatrocinadorDTOUpdateResponse> atualizarStatusPatrocinador(
            @PathVariable("id") Integer id,
            @RequestBody PatrocinadorDTOUpdateRequest request){
        return  ResponseEntity.ok(patrocinadorService.atualizarStatusPatrocinador(id, request));
    }

    @DeleteMapping("/apagar/{id}")
    @Operation(summary = "Apagar registro de patrocinador", description = "Endpoint para apagar um patrocinador pelo id")
    public  ResponseEntity apagarPatrocinador(@PathVariable("id") Integer id){
        patrocinadorService.apagarPatrocinador(id);
        return ResponseEntity.noContent().build();
    }
}