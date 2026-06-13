package com.agencia.viagens.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "pacotes_viagem")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PacoteViagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome do pacote é obrigatório")
    @Column(nullable = false)
    private String nome;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destino_id", nullable = false)
    private Destino destino;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;

    @NotNull(message = "Data de partida é obrigatória")
    private LocalDate dataPartida;

    @NotNull(message = "Data de retorno é obrigatória")
    private LocalDate dataRetorno;

    @NotNull(message = "Preço é obrigatório")
    @DecimalMin(value = "0.01", message = "Preço deve ser positivo")
    private Double preco;

    @NotNull(message = "Vagas disponíveis é obrigatório")
    @Min(value = 0, message = "Vagas não pode ser negativo")
    private Integer vagasDisponiveis;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Column(nullable = false)
    @Builder.Default
    private boolean ativo = true;
}
