package com.agencia.viagens.dto;

import jakarta.validation.constraints.*;

public record HotelDTO(
        Long id,
        @NotBlank(message = "Nome é obrigatório") String nome,
        @NotNull(message = "Destino é obrigatório") Long destinoId,
        String destinoNome,
        @NotNull @Min(1) @Max(5) Integer estrelas,
        @NotNull @DecimalMin("0.01") Double precoPorNoite,
        @NotNull @Min(0) Integer quartosDisponiveis,
        boolean ativo
) {}
