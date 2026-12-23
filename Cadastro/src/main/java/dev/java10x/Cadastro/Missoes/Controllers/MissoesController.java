package dev.java10x.Cadastro.Missoes.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.java10x.Cadastro.Missoes.Models.MissoesDTO;
import dev.java10x.Cadastro.Missoes.Services.MissoesServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class MissoesController {

    private final MissoesServices missoesServices;
    
    @GetMapping("/missoes/listar")
    public ResponseEntity<List<MissoesDTO>> listarMissoes(){
        return ResponseEntity.status(HttpStatus.OK).body(missoesServices.listarMissoes());
    }

    @GetMapping("/missoes/listar/{id}")
    public ResponseEntity<MissoesDTO> listarMissoesPorID(@Valid @PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(missoesServices.listarMissoesByID(id));
    }

    @PostMapping("/missoes/criar")
    public ResponseEntity<MissoesDTO> criarMissoes(MissoesDTO missoesDTO){
        return ResponseEntity.status(HttpStatus.OK).body(missoesServices.criarMissoes(missoesDTO));
    }

}

