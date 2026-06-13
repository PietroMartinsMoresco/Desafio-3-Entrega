package com.agencia.viagens.service;

import com.agencia.viagens.dto.AtividadeTuristicaDTO;
import com.agencia.viagens.entity.AtividadeTuristica;
import com.agencia.viagens.entity.Destino;
import com.agencia.viagens.repository.AtividadeTuristicaRepository;
import com.agencia.viagens.repository.DestinoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AtividadeTuristicaService {

    private final AtividadeTuristicaRepository atividadeRepository;
    private final DestinoRepository destinoRepository;

    public List<AtividadeTuristicaDTO> listarAtivas() {
        return atividadeRepository.findByAtivoTrue()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public AtividadeTuristicaDTO buscarPorId(Long id) {
        return atividadeRepository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("Atividade não encontrada: " + id));
    }

    public List<AtividadeTuristicaDTO> buscarPorDestino(Long destinoId) {
        return atividadeRepository.findByDestinoIdAndAtivoTrue(destinoId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional
    public AtividadeTuristicaDTO criar(AtividadeTuristicaDTO dto) {
        Destino destino = destinoRepository.findById(dto.destinoId())
                .orElseThrow(() -> new RuntimeException("Destino não encontrado: " + dto.destinoId()));

        AtividadeTuristica atividade = AtividadeTuristica.builder()
                .nome(dto.nome())
                .destino(destino)
                .descricao(dto.descricao())
                .preco(dto.preco())
                .duracaoHoras(dto.duracaoHoras())
                .build();

        return toDTO(atividadeRepository.save(atividade));
    }

    @Transactional
    public AtividadeTuristicaDTO atualizar(Long id, AtividadeTuristicaDTO dto) {
        AtividadeTuristica atividade = atividadeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Atividade não encontrada: " + id));

        Destino destino = destinoRepository.findById(dto.destinoId())
                .orElseThrow(() -> new RuntimeException("Destino não encontrado: " + dto.destinoId()));

        atividade.setNome(dto.nome());
        atividade.setDestino(destino);
        atividade.setDescricao(dto.descricao());
        atividade.setPreco(dto.preco());
        atividade.setDuracaoHoras(dto.duracaoHoras());

        return toDTO(atividadeRepository.save(atividade));
    }

    @Transactional
    public void deletar(Long id) {
        AtividadeTuristica atividade = atividadeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Atividade não encontrada: " + id));
        atividade.setAtivo(false);
        atividadeRepository.save(atividade);
    }

    private AtividadeTuristicaDTO toDTO(AtividadeTuristica a) {
        return new AtividadeTuristicaDTO(a.getId(), a.getNome(), a.getDestino().getId(),
                a.getDestino().getNome(), a.getDescricao(), a.getPreco(), a.getDuracaoHoras(), a.isAtivo());
    }
}
