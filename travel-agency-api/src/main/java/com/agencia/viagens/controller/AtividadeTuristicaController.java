package com.agencia.viagens.controller;

import com.agencia.viagens.dto.AtividadeTuristicaDTO;
import com.agencia.viagens.service.AtividadeTuristicaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/atividades")
@RequiredArgsConstructor
public class AtividadeTuristicaController {

    private final AtividadeTuristicaService atividadeService;

    @GetMapping
    public ResponseEntity<List<AtividadeTuristicaDTO>> listar() {
        return ResponseEntity.ok(atividadeService.listarAtivas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AtividadeTuristicaDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(atividadeService.buscarPorId(id));
    }

    @GetMapping("/destino/{destinoId}")
    public ResponseEntity<List<AtividadeTuristicaDTO>> buscarPorDestino(@PathVariable Long destinoId) {
        return ResponseEntity.ok(atividadeService.buscarPorDestino(destinoId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('FUNCIONARIO', 'ADMIN')")
    public ResponseEntity<AtividadeTuristicaDTO> criar(@Valid @RequestBody AtividadeTuristicaDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(atividadeService.criar(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('FUNCIONARIO', 'ADMIN')")
    public ResponseEntity<AtividadeTuristicaDTO> atualizar(@PathVariable Long id,
                                                            @Valid @RequestBody AtividadeTuristicaDTO request) {
        return ResponseEntity.ok(atividadeService.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        atividadeService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
