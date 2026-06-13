package com.agencia.viagens.service;

import com.agencia.viagens.dto.HotelDTO;
import com.agencia.viagens.entity.Destino;
import com.agencia.viagens.entity.Hotel;
import com.agencia.viagens.repository.DestinoRepository;
import com.agencia.viagens.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final HotelRepository hotelRepository;
    private final DestinoRepository destinoRepository;

    public List<HotelDTO> listarAtivos() {
        return hotelRepository.findByAtivoTrue()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public HotelDTO buscarPorId(Long id) {
        return hotelRepository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("Hotel não encontrado: " + id));
    }

    public List<HotelDTO> buscarPorDestino(Long destinoId) {
        return hotelRepository.findByDestinoIdAndAtivoTrue(destinoId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional
    public HotelDTO criar(HotelDTO dto) {
        Destino destino = destinoRepository.findById(dto.destinoId())
                .orElseThrow(() -> new RuntimeException("Destino não encontrado: " + dto.destinoId()));

        Hotel hotel = Hotel.builder()
                .nome(dto.nome())
                .destino(destino)
                .estrelas(dto.estrelas())
                .precoPorNoite(dto.precoPorNoite())
                .quartosDisponiveis(dto.quartosDisponiveis())
                .build();

        return toDTO(hotelRepository.save(hotel));
    }

    @Transactional
    public HotelDTO atualizar(Long id, HotelDTO dto) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel não encontrado: " + id));

        Destino destino = destinoRepository.findById(dto.destinoId())
                .orElseThrow(() -> new RuntimeException("Destino não encontrado: " + dto.destinoId()));

        hotel.setNome(dto.nome());
        hotel.setDestino(destino);
        hotel.setEstrelas(dto.estrelas());
        hotel.setPrecoPorNoite(dto.precoPorNoite());
        hotel.setQuartosDisponiveis(dto.quartosDisponiveis());

        return toDTO(hotelRepository.save(hotel));
    }

    @Transactional
    public void deletar(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel não encontrado: " + id));
        hotel.setAtivo(false);
        hotelRepository.save(hotel);
    }

    private HotelDTO toDTO(Hotel h) {
        return new HotelDTO(h.getId(), h.getNome(), h.getDestino().getId(),
                h.getDestino().getNome(), h.getEstrelas(), h.getPrecoPorNoite(),
                h.getQuartosDisponiveis(), h.isAtivo());
    }
}
