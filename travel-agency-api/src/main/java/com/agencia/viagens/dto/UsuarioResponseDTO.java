package com.agencia.viagens.dto;

import com.agencia.viagens.entity.Perfil;

public record UsuarioResponseDTO(
        Long id,
        String nome,
        String email,
        Perfil perfil,
        boolean ativo
) {}
