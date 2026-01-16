package com.arthurportfolio.gestao_despesas.Service;

import com.arthurportfolio.gestao_despesas.Entity.Funcionarios;
import com.arthurportfolio.gestao_despesas.Repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioService {
    @Autowired
    private FuncionarioRepository repository;
    public Funcionarios salvar(Funcionarios funcionarios){
    return repository.save(funcionarios);

    }
        public List<Funcionarios>listarTodos(){
        return repository.findAll();

        }
}
