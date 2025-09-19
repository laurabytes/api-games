package com.senac.games.controller;

import com.senac.games.dto.request.JogoDTORequest;
import com.senac.games.dto.request.JogoDTOUpdateRequest;
import com.senac.games.dto.response.JogoDTOResponse;
import com.senac.games.dto.response.JogoDTOUpdateResponse;
import com.senac.games.entity.Jogo;
import com.senac.games.service.JogoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/jogo")
@Tag(name="Jogo", description="API para gerenciamento de jogos")
public class JogoController {
    private JogoService jogoService;

    public JogoController(JogoService jogoService) {
        this.jogoService = jogoService;
    }

    @GetMapping("/listar")
    @Operation(summary="Listar jogos", description = "Endpoint para listar todos os jogos")
    public ResponseEntity<List<Jogo>> listarJogos(){
        return ResponseEntity.ok(jogoService.listarJogos());
    }

    @GetMapping("/listarPorJogoId/{jogoId}")
    @Operation(summary = "Listar jogo pelo id", description = "Endpoint para obter jogo pelo id")
    public ResponseEntity<Jogo> listarPorJogoId(@PathVariable("jogoId") Integer jogoId){
        Jogo jogo = jogoService.listarPorJogoId(jogoId);
        if(jogo == null) {
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok(jogo);
        }
    }

    @PostMapping("/criar")
    @Operation(summary = "Criar novo jogo", description = "Endpoint para criar um novo registro de jogo")
    public ResponseEntity<JogoDTOResponse> criarJogo(@Valid @RequestBody JogoDTORequest jogo){
        return ResponseEntity.status(HttpStatus.CREATED).body(jogoService.criarJogo(jogo));
    }

    @PutMapping("/atualizar/{jogoId}")
    @Operation(summary = "Atualizar todos dados do jogo", description = "Endpoint para atualizar o registro de jogo")
    public ResponseEntity<JogoDTOResponse> atualizarJogo(
            @PathVariable("jogoId") Integer jogoId,
            @RequestBody JogoDTORequest jogoDTORequest){

        return ResponseEntity.ok(jogoService.atualizarJogo(jogoId, jogoDTORequest));
    }

    @PatchMapping("/atualizarStatus/{jogoId}")
    @Operation(summary = "Atualizar campo status do jogo", description = "Endpoint para atualizar o status do jogo")
    public ResponseEntity<JogoDTOUpdateResponse> atualizarStatusJogo(
            @PathVariable("jogoId") Integer jogoId,
            @RequestBody JogoDTOUpdateRequest jogoDTOUpdateRequest){
        return  ResponseEntity.ok(jogoService.atualizarStatusJogo(jogoId, jogoDTOUpdateRequest));
    }

    @DeleteMapping("/apagar/{jogoId}")
    @Operation(summary = "Apagar registro de jogo", description = "Endpoint para apagar um jogo pelo id")
    public  ResponseEntity apagarJogo(@PathVariable("jogoId") Integer jogoId){
        jogoService.apagarJogo(jogoId);
        return ResponseEntity.noContent().build();
    }
}