package com.arthurportfolio.gestao_despesas.Repository;

import com.arthurportfolio.gestao_despesas.Entity.Funcionarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionarios, Long> {
}
