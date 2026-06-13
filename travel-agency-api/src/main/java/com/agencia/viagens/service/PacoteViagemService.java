package com.agencia.viagens.service;

import com.agencia.viagens.dto.PacoteViagemDTO;
import com.agencia.viagens.entity.Destino;
import com.agencia.viagens.entity.Hotel;
import com.agencia.viagens.entity.PacoteViagem;
import com.agencia.viagens.repository.DestinoRepository;
import com.agencia.viagens.repository.HotelRepository;
import com.agencia.viagens.repository.PacoteViagemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PacoteViagemService {

    private final PacoteViagemRepository pacoteRepository;
    private final DestinoRepository destinoRepository;
    private final HotelRepository hotelRepository;

    public List<PacoteViagemDTO> listarAtivos() {
        return pacoteRepository.findByAtivoTrue()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public PacoteViagemDTO buscarPorId(Long id) {
        return pacoteRepository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("Pacote não encontrado: " + id));
    }

    public List<PacoteViagemDTO> buscarPorDestino(Long destinoId) {
        return pacoteRepository.findByDestinoIdAndAtivoTrue(destinoId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional
    public PacoteViagemDTO criar(PacoteViagemDTO dto) {
        Destino destino = destinoRepository.findById(dto.destinoId())
                .orElseThrow(() -> new RuntimeException("Destino não encontrado: " + dto.destinoId()));

        Hotel hotel = hotelRepository.findById(dto.hotelId())
                .orElseThrow(() -> new RuntimeException("Hotel não encontrado: " + dto.hotelId()));

        PacoteViagem pacote = PacoteViagem.builder()
                .nome(dto.nome())
                .destino(destino)
                .hotel(hotel)
                .dataPartida(dto.dataPartida())
                .dataRetorno(dto.dataRetorno())
                .preco(dto.preco())
                .vagasDisponiveis(dto.vagasDisponiveis())
                .descricao(dto.descricao())
                .build();

        return toDTO(pacoteRepository.save(pacote));
    }

    @Transactional
    public PacoteViagemDTO atualizar(Long id, PacoteViagemDTO dto) {
        PacoteViagem pacote = pacoteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pacote não encontrado: " + id));

        Destino destino = destinoRepository.findById(dto.destinoId())
                .orElseThrow(() -> new RuntimeException("Destino não encontrado: " + dto.destinoId()));

        Hotel hotel = hotelRepository.findById(dto.hotelId())
                .orElseThrow(() -> new RuntimeException("Hotel não encontrado: " + dto.hotelId()));

        pacote.setNome(dto.nome());
        pacote.setDestino(destino);
        pacote.setHotel(hotel);
        pacote.setDataPartida(dto.dataPartida());
        pacote.setDataRetorno(dto.dataRetorno());
        pacote.setPreco(dto.preco());
        pacote.setVagasDisponiveis(dto.vagasDisponiveis());
        pacote.setDescricao(dto.descricao());

        return toDTO(pacoteRepository.save(pacote));
    }

    @Transactional
    public void deletar(Long id) {
        PacoteViagem pacote = pacoteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pacote não encontrado: " + id));
        pacote.setAtivo(false);
        pacoteRepository.save(pacote);
    }

    private PacoteViagemDTO toDTO(PacoteViagem p) {
        return new PacoteViagemDTO(p.getId(), p.getNome(), p.getDestino().getId(),
                p.getDestino().getNome(), p.getHotel().getId(), p.getHotel().getNome(),
                p.getDataPartida(), p.getDataRetorno(), p.getPreco(),
                p.getVagasDisponiveis(), p.getDescricao(), p.isAtivo());
    }
}
