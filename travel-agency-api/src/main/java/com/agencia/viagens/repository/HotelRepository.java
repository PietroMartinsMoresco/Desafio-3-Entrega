package com.agencia.viagens.repository;

import com.agencia.viagens.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {

    List<Hotel> findByAtivoTrue();

    List<Hotel> findByDestinoIdAndAtivoTrue(Long destinoId);

    List<Hotel> findByEstrelasGreaterThanEqualAndAtivoTrue(Integer estrelas);

    List<Hotel> findByPrecoPorNoiteLessThanEqualAndAtivoTrue(Double preco);
}
