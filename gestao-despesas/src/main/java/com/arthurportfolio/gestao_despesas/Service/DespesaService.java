package com.arthurportfolio.gestao_despesas.Service;

import com.arthurportfolio.gestao_despesas.Entity.Despesa;
import com.arthurportfolio.gestao_despesas.Enums.StatusDespesa;
import com.arthurportfolio.gestao_despesas.Repository.DespesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DespesaService {

    @Autowired
    private DespesaRepository repository;

    public Despesa salvar(Despesa despesa){
        return repository.save(despesa);
    }

    public List<Despesa> listarTodos(){
        return repository.findAll();
    }

    // Adicionei 'Despesa' antes do nome do método
    public Despesa aprovarDespesa(Long id){
        // Mudei de findAllById para findById
        Despesa despesa = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Despesa não encontrada"));

        despesa.setStatus(StatusDespesa.APROVADA);
        return repository.save(despesa);
    }

    public Despesa rejeitarDespesa(Long id){
        Despesa despesa = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Despesa não encontrada"));

        despesa.setStatus(StatusDespesa.REJEITADA);
        return repository.save(despesa);
    }
}