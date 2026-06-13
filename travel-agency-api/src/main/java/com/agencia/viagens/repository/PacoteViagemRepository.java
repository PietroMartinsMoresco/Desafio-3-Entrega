package com.agencia.viagens.repository;

import com.agencia.viagens.entity.PacoteViagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PacoteViagemRepository extends JpaRepository<PacoteViagem, Long> {

    List<PacoteViagem> findByAtivoTrue();

    List<PacoteViagem> findByDestinoIdAndAtivoTrue(Long destinoId);

    List<PacoteViagem> findByVagasDisponiveisGreaterThanAndAtivoTrue(Integer vagas);

    @Query("SELECT p FROM PacoteViagem p WHERE p.dataPartida >= :dataInicio AND p.dataPartida <= :dataFim AND p.ativo = true")
    List<PacoteViagem> findByPeriodo(@Param("dataInicio") LocalDate dataInicio,
                                     @Param("dataFim") LocalDate dataFim);

    @Query("SELECT p FROM PacoteViagem p WHERE p.preco <= :precoMax AND p.ativo = true ORDER BY p.preco ASC")
    List<PacoteViagem> findByPrecoMaximo(@Param("precoMax") Double precoMax);
}
