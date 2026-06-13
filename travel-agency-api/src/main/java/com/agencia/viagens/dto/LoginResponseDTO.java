package com.agencia.viagens.dto;

public record LoginResponseDTO(
        String token,
        String tipo,
        String email,
        String perfil
) {}
