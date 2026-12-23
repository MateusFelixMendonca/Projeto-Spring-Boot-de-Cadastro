package dev.java10x.Cadastro.Missoes.Models;

import java.util.List;

import dev.java10x.Cadastro.Missoes.Models.MissoesModel;
import dev.java10x.Cadastro.Ninjas.Models.NinjaModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MissoesDTO {
    
    private Long id;  
    private String name;
    private String dificuldade;
    private List<NinjaModel> ninjas;
    private MissoesModel.Status status;

}
