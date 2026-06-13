package com.agencia.viagens.config;

import com.agencia.viagens.entity.Perfil;
import com.agencia.viagens.entity.Usuario;
import com.agencia.viagens.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        
        if (!usuarioRepository.existsByEmail("admin@agencia.com")) {
            Usuario admin = Usuario.builder()
                    .nome("Administrador")
                    .email("admin@agencia.com")
                    .senha(passwordEncoder.encode("admin123"))
                    .perfil(Perfil.ROLE_ADMIN)
                    .build();
            usuarioRepository.save(admin);
            log.info("✅ Usuário ADMIN criado: admin@agencia.com / admin123");
        }

        
        if (!usuarioRepository.existsByEmail("funcionario@agencia.com")) {
            Usuario funcionario = Usuario.builder()
                    .nome("Funcionário Teste")
                    .email("funcionario@agencia.com")
                    .senha(passwordEncoder.encode("func123"))
                    .perfil(Perfil.ROLE_FUNCIONARIO)
                    .build();
            usuarioRepository.save(funcionario);
            log.info("✅ Usuário FUNCIONARIO criado: funcionario@agencia.com / func123");
        }

        
        if (!usuarioRepository.existsByEmail("cliente@agencia.com")) {
            Usuario cliente = Usuario.builder()
                    .nome("Cliente Teste")
                    .email("cliente@agencia.com")
                    .senha(passwordEncoder.encode("cliente123"))
                    .perfil(Perfil.ROLE_CLIENTE)
                    .build();
            usuarioRepository.save(cliente);
            log.info("✅ Usuário CLIENTE criado: cliente@agencia.com / cliente123");
        }
    }
}
