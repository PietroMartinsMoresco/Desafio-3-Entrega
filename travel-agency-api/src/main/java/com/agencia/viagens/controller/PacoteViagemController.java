package com.agencia.viagens.controller;

import com.agencia.viagens.dto.PacoteViagemDTO;
import com.agencia.viagens.service.PacoteViagemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacotes")
@RequiredArgsConstructor
public class PacoteViagemController {

    private final PacoteViagemService pacoteService;

    @GetMapping
    public ResponseEntity<List<PacoteViagemDTO>> listar() {
        return ResponseEntity.ok(pacoteService.listarAtivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PacoteViagemDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pacoteService.buscarPorId(id));
    }

    @GetMapping("/destino/{destinoId}")
    public ResponseEntity<List<PacoteViagemDTO>> buscarPorDestino(@PathVariable Long destinoId) {
        return ResponseEntity.ok(pacoteService.buscarPorDestino(destinoId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('FUNCIONARIO', 'ADMIN')")
    public ResponseEntity<PacoteViagemDTO> criar(@Valid @RequestBody PacoteViagemDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pacoteService.criar(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('FUNCIONARIO', 'ADMIN')")
    public ResponseEntity<PacoteViagemDTO> atualizar(@PathVariable Long id,
                                                      @Valid @RequestBody PacoteViagemDTO request) {
        return ResponseEntity.ok(pacoteService.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        pacoteService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
