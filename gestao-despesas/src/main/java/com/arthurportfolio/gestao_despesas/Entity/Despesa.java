package com.arthurportfolio.gestao_despesas.Entity;

import com.arthurportfolio.gestao_despesas.Enums.StatusDespesa;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data // O Lombok cria Getters, Setters e ToString automaticamente (menos código!)
@Entity // Diz ao Spring: "Isso aqui é uma tabela no banco
@Table(name = "tb_despesas")
public class Despesa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descricao;

    private BigDecimal valor;

    private LocalDate data;

    @ManyToOne
    @JoinColumn(name = "funcionario_id")
    private Funcionarios funcionarios;

    @Enumerated(EnumType.STRING) // Grava no banco como texto ("PENDENTE") e não número (0)
    private StatusDespesa status = StatusDespesa.PENDENTE; // Já inicia como Pendente por padrão

}
