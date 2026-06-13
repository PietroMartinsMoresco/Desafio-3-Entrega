package com.agencia.viagens.dto;

import com.agencia.viagens.entity.Perfil;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UsuarioRequestDTO(
        @NotBlank(message = "Nome é obrigatório") String nome,
        @NotBlank @Email(message = "Email inválido") String email,
        @NotBlank(message = "Senha é obrigatória") String senha,
        @NotNull(message = "Perfil é obrigatório") Perfil perfil
) {}
