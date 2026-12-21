package dev.java10x.Cadastro.Ninjas.Controller;

import dev.java10x.Cadastro.Ninjas.Repository.NinjaRepository;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.java10x.Cadastro.Ninjas.Models.NinjaDTO;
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
    
    private final NinjaRepository ninjaRepository;
    //depois de instaciar a classe e criar um construtor pra ela, e so puxar os dados
    private NinjaService ninjaService;

    public NinjaController(NinjaService ninjaService, NinjaRepository ninjaRepository) {
        this.ninjaService = ninjaService;
        this.ninjaRepository = ninjaRepository;
    }

    // Criacao do CRUD 
    
    // Adicionar ninja (CREATE)
    @PostMapping("/criar")
    public ResponseEntity<String> criarNinja(@RequestBody @Valid NinjaDTO ninjaDTO) {
        NinjaDTO ninjaNovo = ninjaService.criarNinja(ninjaDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body("Ninja criado com sucesso: " + ninjaNovo.getNome() + "Com id igual a: " + ninjaNovo.getId());
    }
    
    // Mostrar todos os ninjas (READ)
    @GetMapping("/listar")
    public ResponseEntity<List<NinjaDTO>> listarNinjas() {
        return ResponseEntity.status(HttpStatus.OK).body(ninjaService.listarNinjas());
    }

    // Mostrar ninja por id (READ)
    @GetMapping("/listar/{id}")
    public ResponseEntity<NinjaDTO> listarNinjasPorId(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(ninjaService.listarNinjasById(id));
    }

    // Alterar dados dos ninjas (UPDATE)
    @PutMapping("/alterar/{id}")
    public ResponseEntity<String> alterarNinjaPorId(@PathVariable Long id, @RequestBody NinjaDTO ninja) {
        ninjaService.atualizarNinja(id, ninja);
        return ResponseEntity.status(HttpStatus.OK).body("Ninja atualizado com sucesso: " + ninja);
    }

    // Deletar Ninja (DELETE)
    @DeleteMapping("/deletar/{id}")
    public void deletarNinja(@PathVariable long id) {
       ninjaService.deletarNinja(id);
    }

 
}
