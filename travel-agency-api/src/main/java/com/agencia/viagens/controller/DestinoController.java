package com.agencia.viagens.controller;

import com.agencia.viagens.dto.DestinoDTO;
import com.agencia.viagens.service.DestinoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/destinos")
@RequiredArgsConstructor
public class DestinoController {

    private final DestinoService destinoService;

    @GetMapping
    public ResponseEntity<List<DestinoDTO>> listar() {
        return ResponseEntity.ok(destinoService.listarAtivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DestinoDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(destinoService.buscarPorId(id));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<DestinoDTO>> buscarPorNome(@RequestParam String nome) {
        return ResponseEntity.ok(destinoService.buscarPorNome(nome));
    }

    
    @PostMapping
    @PreAuthorize("hasAnyRole('FUNCIONARIO', 'ADMIN')")
    public ResponseEntity<DestinoDTO> criar(@Valid @RequestBody DestinoDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(destinoService.criar(request));
    }

    
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('FUNCIONARIO', 'ADMIN')")
    public ResponseEntity<DestinoDTO> atualizar(@PathVariable Long id,
                                                  @Valid @RequestBody DestinoDTO request) {
        return ResponseEntity.ok(destinoService.atualizar(id, request));
    }

    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        destinoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
