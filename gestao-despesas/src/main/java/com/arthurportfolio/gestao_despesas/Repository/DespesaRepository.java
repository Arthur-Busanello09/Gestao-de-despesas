package com.arthurportfolio.gestao_despesas.Repository;

import com.arthurportfolio.gestao_despesas.Entity.Despesa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DespesaRepository extends JpaRepository<Despesa, Long> {
}
