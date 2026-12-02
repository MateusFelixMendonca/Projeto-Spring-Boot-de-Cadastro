package dev.java10x.Cadastro.Ninjas.Models;

import java.util.List;

import org.hibernate.annotations.ManyToAny;

import dev.java10x.Cadastro.Missoes.Models.MissoesModel;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//ele transforma uma classe em uma entendidade do banco de dados
// JPA = Java Persistence API
@Entity
@Table(name = "tb_cadastro")
@NoArgsConstructor 
@AllArgsConstructor 
@Data 
public class NinjaModel {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;
    private String nome;
    private String email;
    private int idade;

    //@ManyToOne um ninja tem uma unica missao
    @ManyToAny
    @JoinColumn(name = "missoes_id") //Foreign Key  
    private MissoesModel missoes;

   
}
