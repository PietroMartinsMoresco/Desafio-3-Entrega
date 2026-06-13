package com.agencia.viagens.repository;

import com.agencia.viagens.entity.AtividadeTuristica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AtividadeTuristicaRepository extends JpaRepository<AtividadeTuristica, Long> {

    List<AtividadeTuristica> findByAtivoTrue();

    List<AtividadeTuristica> findByDestinoIdAndAtivoTrue(Long destinoId);

    List<AtividadeTuristica> findByPrecoBetweenAndAtivoTrue(Double precoMin, Double precoMax);
}
