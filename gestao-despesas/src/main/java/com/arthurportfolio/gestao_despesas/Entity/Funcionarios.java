package com.arthurportfolio.gestao_despesas.Entity;

import jakarta.persistence.*;
import lombok.Data;
@Data // O Lombok cria Getters, Setters e ToString automaticamente (menos código!)
@Entity // Diz ao Spring: "Isso aqui é uma tabela no banco"
@Table(name = "tb_funcionarios") // Nome que a tabela terá no Postgres

public class Funcionarios {
    @Id // Chave Primária
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment (Serial)
    private Long id;

    @Column(nullable = false) // Não aceita nulo
    private String nome;

    @Column(unique = true, nullable = false) // Email único
    private String email;

    private String cargo;
}
