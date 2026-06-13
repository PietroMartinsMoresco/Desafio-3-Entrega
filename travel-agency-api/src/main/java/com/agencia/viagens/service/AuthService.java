package com.agencia.viagens.service;

import com.agencia.viagens.dto.LoginRequestDTO;
import com.agencia.viagens.dto.LoginResponseDTO;
import com.agencia.viagens.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UsuarioService usuarioService;
    private final JwtUtil jwtUtil;

    public LoginResponseDTO autenticar(LoginRequestDTO dto) {
        // Autentica via Spring Security (verifica email e senha)
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.email(), dto.senha())
        );

        // Carrega os detalhes do usuário
        UserDetails userDetails = usuarioService.loadUserByUsername(dto.email());

        // Gera o token JWT
        String token = jwtUtil.gerarToken(userDetails);

        return new LoginResponseDTO(token, "Bearer", userDetails.getUsername(),
                userDetails.getAuthorities().iterator().next().getAuthority());
    }
}
