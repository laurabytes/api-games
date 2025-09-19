package com.senac.games.service;

import com.senac.games.dto.request.PremioDTORequest;
import com.senac.games.dto.request.PremioDTOUpdateRequest;
import com.senac.games.dto.response.PremioDTOResponse;
import com.senac.games.dto.response.PremioDTOUpdateResponse;
import com.senac.games.entity.Premio;
import com.senac.games.repository.PremioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PremioService {

    private PremioRepository premioRepository;

    public PremioService(PremioRepository premioRepository) {
        this.premioRepository = premioRepository;
    }

    public List<Premio> listarPremios(){
        return this.premioRepository.listarPremios();
    }

    public Premio listarPorPremioId(Integer id) {
        return this.premioRepository.obterPremioPeloId(id);
    }

    public PremioDTOResponse criarPremio(PremioDTORequest request) {
        Premio premio = new Premio();
        premio.setDescricao(request.getDescricao());
        premio.setOrdemPremiacao(request.getOrdemPremiacao());
        premio.setCategoria(request.getCategoria());
        premio.setStatus(request.getStatus());

        Premio premioSalvo = this.premioRepository.save(premio);

        PremioDTOResponse response = new PremioDTOResponse();
        response.setId(premioSalvo.getId());
        response.setDescricao(premioSalvo.getDescricao());
        response.setOrdemPremiacao(premioSalvo.getOrdemPremiacao());
        response.setCategoria(premioSalvo.getCategoria());
        response.setStatus(premioSalvo.getStatus());

        return response;
    }

    public PremioDTOResponse atualizarPremio(Integer id, PremioDTORequest request) {
        Premio premio = this.listarPorPremioId(id);

        if (premio != null){
            premio.setDescricao(request.getDescricao());
            premio.setOrdemPremiacao(request.getOrdemPremiacao());
            premio.setCategoria(request.getCategoria());
            premio.setStatus(request.getStatus());

            Premio premioSalvo = premioRepository.save(premio);

            PremioDTOResponse response = new PremioDTOResponse();
            response.setId(premioSalvo.getId());
            response.setDescricao(premioSalvo.getDescricao());
            response.setOrdemPremiacao(premioSalvo.getOrdemPremiacao());
            response.setCategoria(premioSalvo.getCategoria());
            response.setStatus(premioSalvo.getStatus());
            return response;
        } else {
            return null;
        }
    }

    public PremioDTOUpdateResponse atualizarStatusPremio(Integer id, PremioDTOUpdateRequest request) {
        Premio premio = this.listarPorPremioId(id);

        if (premio != null) {
            premio.setStatus(request.getStatus());

            Premio premioSalvo = premioRepository.save(premio);

            PremioDTOUpdateResponse response = new PremioDTOUpdateResponse();
            response.setId(premioSalvo.getId());
            response.setStatus(premioSalvo.getStatus());

            return response;
        } else {
            return null;
        }
    }

    public void apagarPremio(Integer id){
        premioRepository.apagadoLogicoPremio(id);
    }
}