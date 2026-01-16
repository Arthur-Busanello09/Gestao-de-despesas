package com.arthurportfolio.gestao_despesas.Controller;

import com.arthurportfolio.gestao_despesas.Entity.Funcionarios;
import com.arthurportfolio.gestao_despesas.Service.FuncionarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {
    @Autowired
    private FuncionarioService Service;

    @PostMapping
    public ResponseEntity<Funcionarios> cadastrar(@RequestBody Funcionarios funcionarios){
        Funcionarios novoFuncionario = Service.salvar(funcionarios);

        return ResponseEntity.ok(novoFuncionario);
    }
    @GetMapping
    public ResponseEntity<List<Funcionarios>> Listar(){
        return ResponseEntity.ok(Service.listarTodos());
    }

}