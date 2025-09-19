package com.senac.games.service;

import com.senac.games.dto.request.InscricaoRequest;
import com.senac.games.dto.response.InscricaoResponse;
import com.senac.games.entity.Inscricao;
import com.senac.games.entity.Jogo;
import com.senac.games.entity.Participante;
import com.senac.games.repository.InscricaoRepository;
import com.senac.games.repository.JogoRepository;
import com.senac.games.repository.ParticipanteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class InscricaoService {
    private final InscricaoRepository inscricaoRepository;
    private final ParticipanteRepository participanteRepository;
    private final JogoRepository jogoRepository;


    public InscricaoService(InscricaoRepository inscricaoRepository, ParticipanteRepository participanteRepository, JogoRepository jogoRepository) {
        this.inscricaoRepository = inscricaoRepository;
        this.participanteRepository = participanteRepository;
        this.jogoRepository = jogoRepository;
    }

    public List<InscricaoResponse> listarInscricoes() {
        List<Inscricao> inscricoes = inscricaoRepository.findAll();
        List<InscricaoResponse> responses = new ArrayList<>();

        for (Inscricao inscricao : inscricoes) {
            InscricaoResponse response = new InscricaoResponse();
            response.setId(inscricao.getId());
            response.setData(inscricao.getData());
            response.setStatus(inscricao.getStatus());
            response.setNomeParticipante(inscricao.getParticipante().getNome());
            response.setNomeJogo(inscricao.getJogo().getNome());
            responses.add(response);
        }
        return responses;
    }

    public InscricaoResponse criarInscricao(InscricaoRequest request) {
        Participante participante = participanteRepository.obterParticipantePeloId(request.getIdParticipante());
        Jogo jogo = jogoRepository.obterJogoPeloId(request.getIdJogo());

        if (participante != null && jogo != null) {
            Inscricao inscricao = new Inscricao();
            inscricao.setParticipante(participante);
            inscricao.setJogo(jogo);
            inscricao.setData(LocalDateTime.now());
            inscricao.setStatus(1); // Status Ativo por padrão

            Inscricao inscricaoSalva = inscricaoRepository.save(inscricao);

            InscricaoResponse response = new InscricaoResponse();
            response.setId(inscricaoSalva.getId());
            response.setData(inscricaoSalva.getData());
            response.setStatus(inscricaoSalva.getStatus());
            response.setNomeParticipante(inscricaoSalva.getParticipante().getNome());
            response.setNomeJogo(inscricaoSalva.getJogo().getNome());

            return response;
        }
        return null;
    }
}