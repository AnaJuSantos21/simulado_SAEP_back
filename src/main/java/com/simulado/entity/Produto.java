package com.simulado.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "produto") // Nome da tabela em minúsculo e singular
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id") // Mapeia para a coluna 'id_produto'
    private Long id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "descricao")
    private String descricao;

    @Column(name = "precoCusto")
    private Double precoCusto; // Usar Double para valores monetários

    @Column(name = "precoVenda")
    private Double precoVenda;

    @Column(name = "estoqueMinimo")
    private Double estoqueMinimo;

    @Column(name = "marca")
    private String marca;

    @Column(name = "modelo")
    private String modelo;

    @Column(name = "anoFabricacao")
    private String anoFabricacao;

    @Column(name = "compatibilidade")
    private String compatibilidade;
}