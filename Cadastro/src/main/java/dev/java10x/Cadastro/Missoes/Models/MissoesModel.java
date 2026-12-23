package dev.java10x.Cadastro.Missoes.Models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import dev.java10x.Cadastro.Ninjas.Models.NinjaModel;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity 
@Table(name = "tb_missoes") 
@AllArgsConstructor 
@NoArgsConstructor 
@Data 
@ToString
public class MissoesModel {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String dificuldade;

    //Uma missao pode ter varios ninjas
    @OneToMany (mappedBy = "missoes")
    @JsonIgnore
    private List<NinjaModel> ninjas;

    @Enumerated(EnumType.STRING)
    private Status status;

    public enum Status{
        Nova,
        Em_Andamento,
        Falha,
        Concluida
    }


}
