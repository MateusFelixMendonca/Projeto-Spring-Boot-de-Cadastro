package dev.java10x.Cadastro.Ninjas.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.java10x.Cadastro.Ninjas.Models.NinjaModel;

public interface NinjaRepository extends JpaRepository<NinjaModel, Long>{
    boolean existsByEmail(String email);
}
