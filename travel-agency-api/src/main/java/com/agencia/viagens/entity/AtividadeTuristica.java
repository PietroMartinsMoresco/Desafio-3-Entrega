package com.agencia.viagens.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "atividades_turisticas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AtividadeTuristica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome da atividade é obrigatório")
    @Column(nullable = false)
    private String nome;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destino_id", nullable = false)
    private Destino destino;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @NotNull(message = "Preço é obrigatório")
    @DecimalMin(value = "0.01", message = "Preço deve ser positivo")
    private Double preco;

    @NotNull(message = "Duração em horas é obrigatória")
    @Min(value = 1, message = "Duração mínima é 1 hora")
    private Integer duracaoHoras;

    @Column(nullable = false)
    @Builder.Default
    private boolean ativo = true;
}
