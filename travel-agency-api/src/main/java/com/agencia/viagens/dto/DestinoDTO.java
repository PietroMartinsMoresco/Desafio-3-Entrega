package com.agencia.viagens.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DestinoDTO(
        Long id,
        @NotBlank(message = "Nome é obrigatório") String nome,
        @NotBlank(message = "País é obrigatório") String pais,
        String descricao,
        @NotNull(message = "Temperatura média é obrigatória") Double temperaturaMedia,
        boolean ativo
) {}
