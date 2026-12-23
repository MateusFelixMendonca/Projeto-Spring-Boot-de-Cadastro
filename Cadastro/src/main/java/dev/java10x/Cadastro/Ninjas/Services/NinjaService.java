package dev.java10x.Cadastro.Ninjas.Services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import dev.java10x.Cadastro.Ninjas.Models.NinjaDTO;
import dev.java10x.Cadastro.Ninjas.Models.NinjaMapper;
import dev.java10x.Cadastro.Ninjas.Models.NinjaModel;
import dev.java10x.Cadastro.Ninjas.Repository.NinjaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NinjaService {
    
    private final NinjaRepository ninjaRepository;
    private final NinjaMapper ninjaMapper;

    // Listar todos os meus ninjas
    public List<NinjaDTO> listarNinjas(){
        List<NinjaModel> ninjas = ninjaRepository.findAll();
        return ninjas.stream()
            .map(ninjaMapper::map)
            .collect(Collectors.toList());
    }

    public NinjaDTO listarNinjasById(Long id){
        Optional<NinjaModel> ninjaPorId = ninjaRepository.findById(id);
        return ninjaPorId.map(ninjaMapper::map).orElse(null);
    }

    public NinjaDTO criarNinja(NinjaDTO ninjaDTO){
        if(ninjaRepository.existsByEmail(ninjaDTO.getEmail())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Credenciais inválidas");
        }

        NinjaModel ninja = ninjaMapper.map(ninjaDTO);

        ninja = ninjaRepository.save(ninja);

        return ninjaMapper.map(ninja);
    }

    public void deletarNinja(Long id){
        NinjaModel ninja = ninjaRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Ninja não encontrado com o id: " + id));

        if(ninja.getMissoes() != null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Não é possivel excluir um ninja que esteja em uma missão");
        }

        ninjaRepository.delete(ninja);
    }

    public NinjaDTO atualizarNinja(Long id, NinjaDTO ninjaAtualizado){
        NinjaModel ninja = ninjaRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ninja não enctonrado com id: " + id));
        
        boolean emailMudou = !ninja.getEmail().equalsIgnoreCase(ninjaAtualizado.getEmail());
        if (emailMudou && ninjaRepository.existsByEmail(ninjaAtualizado.getEmail())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Este e-mail já está em uso por outro ninja.");
        }
        
        NinjaModel ninjaModel = ninjaMapper.map(ninjaAtualizado);

        ninja.setEmail(ninjaModel.getEmail());
        ninja.setIdade(ninjaModel.getIdade());
        ninja.setImgUrl(ninjaModel.getImgUrl());
        ninja.setNome(ninjaModel.getNome());
        ninja.setMissoes(ninjaModel.getMissoes());
        ninja.setRank(ninjaModel.getRank());

        ninjaRepository.save(ninja);

        return ninjaMapper.map(ninja);
    }


}