package com.agencia.viagens.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record PacoteViagemDTO(
        Long id,
        @NotBlank(message = "Nome é obrigatório") String nome,
        @NotNull Long destinoId,
        String destinoNome,
        @NotNull Long hotelId,
        String hotelNome,
        @NotNull LocalDate dataPartida,
        @NotNull LocalDate dataRetorno,
        @NotNull @DecimalMin("0.01") Double preco,
        @NotNull @Min(0) Integer vagasDisponiveis,
        String descricao,
        boolean ativo
) {}
