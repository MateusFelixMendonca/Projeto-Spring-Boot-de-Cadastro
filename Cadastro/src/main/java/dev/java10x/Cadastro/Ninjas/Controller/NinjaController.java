package dev.java10x.Cadastro.Ninjas.Controller;

import dev.java10x.Cadastro.Ninjas.Repository.NinjaRepository;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.java10x.Cadastro.Ninjas.Models.NinjaModel;
import dev.java10x.Cadastro.Ninjas.Services.NinjaService;
import jakarta.validation.Valid;
import tools.jackson.core.json.async.NonBlockingJsonParserBase;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController 
@RequestMapping 
public class NinjaController {
    
    private final Cadastro.Ninjas.Repository.NinjaRepository ninjaRepository;
    //depois de instaciar a classe e criar um construtor pra ela, e so puxar os dados
    private NinjaService ninjaService;

    public NinjaController(NinjaService ninjaService, Cadastro.Ninjas.Repository.NinjaRepository ninjaRepository) {
        this.ninjaService = ninjaService;
        this.ninjaRepository = ninjaRepository;
    }



    @GetMapping("/boasVindas")
    public String boasVindas() {
        return "Hello World";
    }

    // Criacao do CRUD 
    
    // Adicionar ninja (CREATE)
    @PostMapping("/criar")
    public NinjaModel criarNinja(@RequestBody @Valid NinjaModel ninjaModel) {
        return ninjaService.criarNinja(ninjaModel);
    }
    
    // Mostrar todos os ninjas (READ)
    @GetMapping("/listar")
    public List<NinjaModel> listarNinjas() {
        return ninjaService.listarNinjas();
    }

    // Mostrar ninja por id (READ)
    @GetMapping("/listar/{id}")
    public NinjaModel listarNinjasPorId(@PathVariable Long id) {
        return ninjaService.listarNinjasById(id);
    }


    // Alterar dados dos ninjas (UPDATE)
    @PutMapping("/alterar/{id}")
    public NinjaModel alterarNinjaPorId(@PathVariable Long id, @RequestBody NinjaModel ninja) {
        return ninjaService.atualizarNinja(id, ninja);
    }

    // Deletar Ninja (DELETE)
    @DeleteMapping("/deletar/{id}")
    public void deletarNinja(@PathVariable long id) {
       ninjaService.deletarNinja(id);
    }


}
