package com.agencia.viagens.controller;

import com.agencia.viagens.dto.HotelDTO;
import com.agencia.viagens.service.HotelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hoteis")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService hotelService;

    @GetMapping
    public ResponseEntity<List<HotelDTO>> listar() {
        return ResponseEntity.ok(hotelService.listarAtivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HotelDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(hotelService.buscarPorId(id));
    }

    @GetMapping("/destino/{destinoId}")
    public ResponseEntity<List<HotelDTO>> buscarPorDestino(@PathVariable Long destinoId) {
        return ResponseEntity.ok(hotelService.buscarPorDestino(destinoId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('FUNCIONARIO', 'ADMIN')")
    public ResponseEntity<HotelDTO> criar(@Valid @RequestBody HotelDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelService.criar(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('FUNCIONARIO', 'ADMIN')")
    public ResponseEntity<HotelDTO> atualizar(@PathVariable Long id,
                                               @Valid @RequestBody HotelDTO request) {
        return ResponseEntity.ok(hotelService.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        hotelService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
