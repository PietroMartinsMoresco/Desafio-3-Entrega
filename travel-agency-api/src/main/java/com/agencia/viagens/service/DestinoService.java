package com.agencia.viagens.service;

import com.agencia.viagens.dto.DestinoDTO;
import com.agencia.viagens.entity.Destino;
import com.agencia.viagens.repository.DestinoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DestinoService {

    private final DestinoRepository destinoRepository;

    public List<DestinoDTO> listarAtivos() {
        return destinoRepository.findByAtivoTrue()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<DestinoDTO> listarTodos() {
        return destinoRepository.findAll()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public DestinoDTO buscarPorId(Long id) {
        return destinoRepository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("Destino não encontrado: " + id));
    }

    public List<DestinoDTO> buscarPorNome(String nome) {
        return destinoRepository.findByNomeContainingIgnoreCaseAndAtivoTrue(nome)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional
    public DestinoDTO criar(DestinoDTO dto) {
        Destino destino = Destino.builder()
                .nome(dto.nome())
                .pais(dto.pais())
                .descricao(dto.descricao())
                .temperaturaMedia(dto.temperaturaMedia())
                .build();
        return toDTO(destinoRepository.save(destino));
    }

    @Transactional
    public DestinoDTO atualizar(Long id, DestinoDTO dto) {
        Destino destino = destinoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Destino não encontrado: " + id));

        destino.setNome(dto.nome());
        destino.setPais(dto.pais());
        destino.setDescricao(dto.descricao());
        destino.setTemperaturaMedia(dto.temperaturaMedia());

        return toDTO(destinoRepository.save(destino));
    }

    @Transactional
    public void deletar(Long id) {
        Destino destino = destinoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Destino não encontrado: " + id));
        destino.setAtivo(false);
        destinoRepository.save(destino);
    }

    private DestinoDTO toDTO(Destino d) {
        return new DestinoDTO(d.getId(), d.getNome(), d.getPais(), d.getDescricao(),
                d.getTemperaturaMedia(), d.isAtivo());
    }
}
