package dev.java10x.Cadastro.Missoes.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.java10x.Cadastro.Missoes.Models.MissoesModel;

public interface MissoesRepository extends JpaRepository<MissoesModel, Long> {
    boolean existsByName(String name);
}
