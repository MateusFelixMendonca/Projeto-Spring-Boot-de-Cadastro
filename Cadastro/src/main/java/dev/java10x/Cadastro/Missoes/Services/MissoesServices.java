package dev.java10x.Cadastro.Missoes.Services;

import dev.java10x.Cadastro.Ninjas.Repository.NinjaRepository;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import dev.java10x.Cadastro.Missoes.Models.MissoesDTO;
import dev.java10x.Cadastro.Missoes.Models.MissoesMapper;
import dev.java10x.Cadastro.Missoes.Models.MissoesModel;
import dev.java10x.Cadastro.Missoes.Repository.MissoesRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MissoesServices {

    private final MissoesRepository missoesRepository;
    private final MissoesMapper missoesMapper;


    
    public List<MissoesDTO> listarMissoes() {
        List<MissoesModel> missoes = missoesRepository.findAll();
        return missoes.stream()
                .map(missoesMapper::map)
                .toList();
    }

    public MissoesDTO listarMissoesByID(Long id){
        Optional<MissoesModel> missao = missoesRepository.findById(id);
        return missao.map(missoesMapper::map).orElse(null);
    }

    public MissoesDTO criarMissoes(MissoesDTO missoesDTO){
        MissoesModel novaMissao = missoesMapper.map(missoesDTO);
        if(missoesRepository.existsByName(novaMissao.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Já existe uma missão com esse mesmo nome.");
        }

        missoesRepository.save(novaMissao);
        return missoesMapper.map(novaMissao);
    }

    public MissoesDTO atualizarMissoes(Long id, MissoesDTO missoesDTO){
        MissoesModel antigaMissao = missoesRepository.findById(id).orElse(null);

        if(missoesRepository.existsByName(missoesDTO.getName()) && !antigaMissao.getName().equalsIgnoreCase(missoesDTO.getName()) ){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O nome já esta em uso por outra missão.");
        }

        if (missoesDTO.getName() == null || missoesDTO.getName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O nome da missão é obrigatório.");
        }

        antigaMissao.setName(missoesDTO.getName());
        antigaMissao.setDificuldade(missoesDTO.getDificuldade());
        antigaMissao.setStatus(missoesDTO.get);
        if(missoesDTO.getNinjas() != null){
            antigaMissao.setNinjas(missoesDTO.getNinjas());
        }
        
        missoesRepository.save(antigaMissao);
        return missoesMapper.map(antigaMissao);
    }

    public void deletarMissoes(Long id){
        MissoesModel missao = missoesRepository.findById(id).orElse(null);
        if(missao.getNinjas() != null){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ainda existem ninjas presentes nessa missão, não sendo possivel excluir a missão!");
        }

        missoesRepository.delete(missao);
    }


}
