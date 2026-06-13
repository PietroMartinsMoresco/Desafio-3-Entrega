package com.agencia.viagens.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "hoteis")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome do hotel é obrigatório")
    @Column(nullable = false)
    private String nome;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destino_id", nullable = false)
    private Destino destino;

    @NotNull(message = "Número de estrelas é obrigatório")
    @Min(value = 1, message = "Mínimo 1 estrela")
    @Max(value = 5, message = "Máximo 5 estrelas")
    private Integer estrelas;

    @NotNull(message = "Preço por noite é obrigatório")
    @DecimalMin(value = "0.01", message = "Preço deve ser positivo")
    private Double precoPorNoite;

    @NotNull(message = "Quartos disponíveis é obrigatório")
    @Min(value = 0, message = "Quartos disponíveis não pode ser negativo")
    private Integer quartosDisponiveis;

    @Column(nullable = false)
    @Builder.Default
    private boolean ativo = true;
}
