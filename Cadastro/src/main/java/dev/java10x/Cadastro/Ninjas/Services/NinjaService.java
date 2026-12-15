package dev.java10x.Cadastro.Ninjas.Services;

import java.util.List;
import java.util.Optional;

import org.aspectj.bridge.Message;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import dev.java10x.Cadastro.Ninjas.Models.NinjaModel;
import dev.java10x.Cadastro.Ninjas.Repository.NinjaRepository;

@Service
public class NinjaService {
    
    private NinjaRepository ninjaRepository;

    public NinjaService(NinjaRepository ninjaRepository){
        this.ninjaRepository = ninjaRepository;
    }

    // Listar todos os meus ninjas
    public List<NinjaModel> listarNinjas(){
        return ninjaRepository.findAll();
    }

    public NinjaModel listarNinjasById(Long id){
        Optional<NinjaModel> ninjaModel = ninjaRepository.findById(id);
        return ninjaModel.orElse(null);
    }

    public NinjaModel criarNinja(NinjaModel ninja){
        if(ninjaRepository.existsByEmail(ninja.getEmail())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Credenciais inválidas");
        }

        return ninjaRepository.save(ninja);
    }

    public void deletarNinja(Long id){
        NinjaModel ninja = ninjaRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Ninja não encontrado com o id: " + id));

        if(ninja.getMissoes() != null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Não é possivel excluir um ninja que esteja em uma missão");
        }

        ninjaRepository.delete(ninja);
    }

    public NinjaModel atualizarNinja(Long id, NinjaModel ninjaAtualizado){
        NinjaModel ninja = ninjaRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ninja não enctonrado com id: " + id));
        if(ninjaRepository.existsByEmail(ninja.getEmail())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Credenciais incorretas, ou já presentes no sistema.");
        }

        ninja.setEmail(ninjaAtualizado.getEmail());
        ninja.setIdade(ninjaAtualizado.getIdade());
        ninja.setImgUrl(ninjaAtualizado.getImgUrl());
        ninja.setNome(ninjaAtualizado.getNome());
        ninja.setMissoes(ninjaAtualizado.getMissoes());

        return ninjaRepository.save(ninja);
    }


}
