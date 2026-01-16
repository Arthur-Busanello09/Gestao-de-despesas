package com.arthurportfolio.gestao_despesas.Controller;

import com.arthurportfolio.gestao_despesas.Entity.Despesa;
import com.arthurportfolio.gestao_despesas.Service.DespesaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/despesas")
public class DespesaController {
    @Autowired
    private DespesaService service;

    @PostMapping
    public ResponseEntity<Despesa> cadastrar(@RequestBody Despesa despesa){
        Despesa novaDespesa = service.salvar(despesa);

        return ResponseEntity.ok(novaDespesa);
    }
    @GetMapping
    public ResponseEntity<List<Despesa>> listar(){
        return ResponseEntity.ok(service.listarTodos());
    }

    @PutMapping("/{id}/aprovar") // A URL será: localhost:8080/despesas/1/aprovar
    public ResponseEntity<Despesa> aprovar(@PathVariable Long id) {
        Despesa despesaAprovada = service.aprovarDespesa(id);
        return ResponseEntity.ok(despesaAprovada);
    }
    @PutMapping("/{id}/rejeitar") // A URL será: localhost:8080/despesas/1/rejeitar
    public ResponseEntity<Despesa> rejeitar(@PathVariable Long id) {
        Despesa despesaRejeitada = service.rejeitarDespesa(id);
        return ResponseEntity.ok(despesaRejeitada);
    }

}

