package com.senac.games.service;

import com.senac.games.dto.request.PatrocinadorDTORequest;
import com.senac.games.dto.request.PatrocinadorDTOUpdateRequest;
import com.senac.games.dto.response.PatrocinadorDTOResponse;
import com.senac.games.dto.response.PatrocinadorDTOUpdateResponse;
import com.senac.games.entity.Patrocinador;
import com.senac.games.repository.PatrocinadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatrocinadorService {

    private PatrocinadorRepository patrocinadorRepository;

    public PatrocinadorService(PatrocinadorRepository patrocinadorRepository) {
        this.patrocinadorRepository = patrocinadorRepository;
    }

    public List<Patrocinador> listarPatrocinadores(){
        return this.patrocinadorRepository.listarPatrocinadores();
    }

    public Patrocinador listarPorPatrocinadorId(Integer id) {
        return this.patrocinadorRepository.obterPatrocinadorPeloId(id);
    }

    public PatrocinadorDTOResponse criarPatrocinador(PatrocinadorDTORequest request) {
        Patrocinador patrocinador = new Patrocinador();
        patrocinador.setNome(request.getNome());
        patrocinador.setRepresentanteNome(request.getRepresentanteNome());
        patrocinador.setStatus(request.getStatus());

        Patrocinador patrocinadorSalvo = this.patrocinadorRepository.save(patrocinador);

        PatrocinadorDTOResponse response = new PatrocinadorDTOResponse();
        response.setId(patrocinadorSalvo.getId());
        response.setNome(patrocinadorSalvo.getNome());
        response.setRepresentanteNome(patrocinadorSalvo.getRepresentanteNome());
        response.setStatus(patrocinadorSalvo.getStatus());

        return response;
    }

    public PatrocinadorDTOResponse atualizarPatrocinador(Integer id, PatrocinadorDTORequest request) {
        Patrocinador patrocinador = this.listarPorPatrocinadorId(id);

        if (patrocinador != null){
            patrocinador.setNome(request.getNome());
            patrocinador.setRepresentanteNome(request.getRepresentanteNome());
            patrocinador.setStatus(request.getStatus());

            Patrocinador patrocinadorSalvo = patrocinadorRepository.save(patrocinador);

            PatrocinadorDTOResponse response = new PatrocinadorDTOResponse();
            response.setId(patrocinadorSalvo.getId());
            response.setNome(patrocinadorSalvo.getNome());
            response.setRepresentanteNome(patrocinadorSalvo.getRepresentanteNome());
            response.setStatus(patrocinadorSalvo.getStatus());
            return response;
        } else {
            return null;
        }
    }

    public PatrocinadorDTOUpdateResponse atualizarStatusPatrocinador(Integer id, PatrocinadorDTOUpdateRequest request) {
        Patrocinador patrocinador = this.listarPorPatrocinadorId(id);

        if (patrocinador != null) {
            patrocinador.setStatus(request.getStatus());

            Patrocinador patrocinadorSalvo = patrocinadorRepository.save(patrocinador);

            PatrocinadorDTOUpdateResponse response = new PatrocinadorDTOUpdateResponse();
            response.setId(patrocinadorSalvo.getId());
            response.setStatus(patrocinadorSalvo.getStatus());

            return response;
        } else {
            return null;
        }
    }

    public void apagarPatrocinador(Integer id){
        patrocinadorRepository.apagadoLogicoPatrocinador(id);
    }
}