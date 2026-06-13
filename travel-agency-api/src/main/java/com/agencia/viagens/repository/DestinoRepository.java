package com.agencia.viagens.repository;

import com.agencia.viagens.entity.Destino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DestinoRepository extends JpaRepository<Destino, Long> {

    List<Destino> findByAtivoTrue();

    List<Destino> findByPaisIgnoreCase(String pais);

    List<Destino> findByNomeContainingIgnoreCaseAndAtivoTrue(String nome);
}
