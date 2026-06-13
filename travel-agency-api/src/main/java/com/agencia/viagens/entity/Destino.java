package com.agencia.viagens.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "destinos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Destino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome do destino é obrigatório")
    @Column(nullable = false)
    private String nome;

    @NotBlank(message = "País é obrigatório")
    @Column(nullable = false)
    private String pais;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @NotNull(message = "Temperatura média é obrigatória")
    private Double temperaturaMedia;

    @Column(nullable = false)
    @Builder.Default
    private boolean ativo = true;
}
