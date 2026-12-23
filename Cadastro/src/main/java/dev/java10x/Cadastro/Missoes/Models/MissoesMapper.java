package dev.java10x.Cadastro.Missoes.Models;

import org.mapstruct.Mapper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Mapper(componentModel = "spring")
public interface MissoesMapper {
    
    MissoesModel map(MissoesDTO missoesDTO);

    MissoesDTO map(MissoesModel missoesModel);

}
