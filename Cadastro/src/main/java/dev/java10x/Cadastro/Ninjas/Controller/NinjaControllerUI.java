package dev.java10x.Cadastro.Ninjas.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import dev.java10x.Cadastro.Ninjas.Models.NinjaDTO;
import dev.java10x.Cadastro.Ninjas.Services.NinjaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/ninjas/ui")
@RequiredArgsConstructor
public class NinjaControllerUI {
    
    private final NinjaService ninjaService;

    @GetMapping("/listar")
    public String listarNinjas(Model model) {
        List<NinjaDTO> ninjas = ninjaService.listarNinjas();
        model.addAttribute("ninjas", ninjas);
        return "listarNinjas"; //Tem que retornar o nome da página que renderiza o html
    }

    // Deletar Ninja (DELETE)
    @DeleteMapping("/deletar/{id}")
    public String deletarNinja(@PathVariable long id) {
       ninjaService.deletarNinja(id);
       return "redirect:/ninjas/ui/listar";
    } 

    // Mostrar ninja por id (READ)
    @GetMapping("/listar/{id}")
    public String listarNinjasPorId(@PathVariable Long id, Model model) {
        NinjaDTO ninja = ninjaService.listarNinjasById(id);
        model.addAttribute(ninja);
        return "listarNinjasPorId";
    }

    @GetMapping("/criar") 
    public String exibirCriacaoNinja(){
        return "criarNinja";
    }

    @PostMapping("/criar")
    public String criarNinja(@Valid @ModelAttribute("ninja") NinjaDTO ninjaDTO, RedirectAttributes redirectAttributes) {
        NinjaDTO ninjaNovo = ninjaService.criarNinja(ninjaDTO);
        redirectAttributes.addFlashAttribute("mensagem", "Ninja cadastrado com sucesso! " + ninjaNovo);
        return "redirect:/listar";
    }

    @GetMapping("/alterar/{id}")
    public String exibirAlterarNinja(@PathVariable Long id, Model model){
        model.addAttribute(ninjaService.listarNinjasById(id));
        return "editarNinja";
    }

    @PutMapping("/alterar/{id}")
    public String alterarNinjaPorId(@PathVariable Long id, @ModelAttribute("ninja") NinjaDTO ninja) {
        ninjaService.atualizarNinja(id, ninja);
        return "redirect:/listar";
    }


}   