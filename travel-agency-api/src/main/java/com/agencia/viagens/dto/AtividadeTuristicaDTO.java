package com.agencia.viagens.dto;

import jakarta.validation.constraints.*;

public record AtividadeTuristicaDTO(
        Long id,
        @NotBlank(message = "Nome é obrigatório") String nome,
        @NotNull Long destinoId,
        String destinoNome,
        String descricao,
        @NotNull @DecimalMin("0.01") Double preco,
        @NotNull @Min(1) Integer duracaoHoras,
        boolean ativo
) {}
