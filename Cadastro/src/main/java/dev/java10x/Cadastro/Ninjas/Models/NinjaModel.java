package dev.java10x.Cadastro.Ninjas.Models;

import java.util.List;

import org.hibernate.annotations.ManyToAny;

import dev.java10x.Cadastro.Missoes.Models.MissoesModel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

//ele transforma uma classe em uma entendidade do banco de dados
// JPA = Java Persistence API
@Entity //diz que essa classe e uma entidade do banco de dados
@Table(name = "tb_cadastro")    //define a tabela e tambem o nome dela
@NoArgsConstructor  //construtor sem parametros
@AllArgsConstructor    //construtor com todos os argumentos
@Data //cria automaticamente os getters e setter
@ToString(exclude = "missoes")
public class NinjaModel {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    @NotBlank(message = "O ninja deve conter um nome.")
    @Column(name = "name")
    private String nome;

    @NotBlank(message = "Email necessário")
    @Column(unique = true)
    private String email;

    @Column(name = "img_url")
    private String imgUrl;
    
    @Column(name = "idade")
    private int idade;

    @Column (name = "rank")
    private String rank;

    //@ManyToOne um ninja tem uma unica missao
    @ManyToOne 
    @JoinColumn(name = "missoes_id", nullable = true) //Foreign Key  
    private MissoesModel missoes;

   
}
