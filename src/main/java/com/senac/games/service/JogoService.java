package com.senac.games.service;

import com.senac.games.dto.request.JogoDTORequest;
import com.senac.games.dto.request.JogoDTOUpdateRequest;
import com.senac.games.dto.response.JogoDTOResponse;
import com.senac.games.dto.response.JogoDTOUpdateResponse;
import com.senac.games.entity.Categoria;
import com.senac.games.entity.Jogo;
import com.senac.games.repository.CategoriaRepository;
import com.senac.games.repository.JogoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JogoService {
    private final JogoRepository jogoRepository;
    private final CategoriaRepository categoriaRepository;

    public JogoService(JogoRepository jogoRepository, CategoriaRepository categoriaRepository) {
        this.jogoRepository = jogoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<Jogo> listarJogos(){
        return this.jogoRepository.listarJogos();
    }


    public Jogo listarPorJogoId(Integer jogoId) {
        return this.jogoRepository.obterJogoPeloId(jogoId);
    }

    public JogoDTOResponse criarJogo(JogoDTORequest jogoDTOrequest) {

        Jogo jogo = new Jogo();
        jogo.setNome(jogoDTOrequest.getNome());
        jogo.setStatus(jogoDTOrequest.getStatus());

        Categoria categoria = categoriaRepository.obterCategoriaPeloId(jogoDTOrequest.getIdCategoria());
        jogo.setCategoria(categoria);

        Jogo jogoSave = this.jogoRepository.save(jogo);

        JogoDTOResponse jogoDTOResponse = new JogoDTOResponse();
        jogoDTOResponse.setId(jogoSave.getId());
        jogoDTOResponse.setNome(jogoSave.getNome());
        jogoDTOResponse.setStatus(jogoSave.getStatus());
        jogoDTOResponse.setIdCategoria(jogoSave.getCategoria().getId());

        return jogoDTOResponse;
    }

    public JogoDTOResponse atualizarJogo(Integer jogoId, JogoDTORequest jogoDTORequest) {
        Jogo jogo = this.listarPorJogoId(jogoId);

        if (jogo != null){
            jogo.setNome(jogoDTORequest.getNome());
            jogo.setStatus(jogoDTORequest.getStatus());

            Categoria categoria = categoriaRepository.obterCategoriaPeloId(jogoDTORequest.getIdCategoria());
            jogo.setCategoria(categoria);

            Jogo jogoSave = jogoRepository.save(jogo);

            JogoDTOResponse jogoDTOResponse = new JogoDTOResponse();
            jogoDTOResponse.setId(jogoSave.getId());
            jogoDTOResponse.setNome(jogoSave.getNome());
            jogoDTOResponse.setStatus(jogoSave.getStatus());
            jogoDTOResponse.setIdCategoria(jogoSave.getCategoria().getId());

            return jogoDTOResponse;
        }else {
            return null;
        }
    }

    public JogoDTOUpdateResponse atualizarStatusJogo(Integer jogoId, JogoDTOUpdateRequest jogoDTOUpdateRequest) {
        Jogo jogo = this.listarPorJogoId(jogoId);

        if (jogo != null) {
            jogo.setStatus(jogoDTOUpdateRequest.getStatus());

            Jogo jogoSave = jogoRepository.save(jogo);

            JogoDTOUpdateResponse response = new JogoDTOUpdateResponse();
            response.setId(jogoSave.getId());
            response.setStatus(jogoSave.getStatus());

            return response;
        }
        else{
            return null;
        }
    }

    public void apagarJogo(Integer jogoId){
        jogoRepository.apagadoLogico(jogoId);
    }
}