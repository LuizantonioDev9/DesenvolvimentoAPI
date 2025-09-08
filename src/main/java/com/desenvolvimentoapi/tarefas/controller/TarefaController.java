package com.desenvolvimentoapi.tarefas.controller;

import com.desenvolvimentoapi.tarefas.controller.dto.TarefaDTO;
import com.desenvolvimentoapi.tarefas.model.Tarefa;
import com.desenvolvimentoapi.tarefas.service.TarefaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("tarefa")
public class TarefaController {

    private TarefaService service;

    public TarefaController(TarefaService service) {this.service = service;}

    @PostMapping
    public ResponseEntity<Tarefa> salvar(@RequestBody TarefaDTO tar) {
        var tarefaEnt = tar.mapearTarefa();
        service.salvar(tarefaEnt);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(tarefaEnt.getId()).toUri();
        return ResponseEntity.created(location).build();
    }

    @GetMapping("{id}")
    public ResponseEntity<TarefaDTO> obterPorId(@PathVariable Integer id) {
        Optional<Tarefa> tarefaOptional = service.obterPorId(id);

        if(tarefaOptional.isPresent()) {
            Tarefa tar = tarefaOptional.get();
            TarefaDTO dto = new TarefaDTO(
                    tar.getNome(),
                    tar.getResponsavel(),
                    tar.getDataEntrega()
            );
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<TarefaDTO>> obter(Tarefa tarefa) {
        List<Tarefa> resultado = service.obter(tarefa);
        List<TarefaDTO> lista = resultado.stream().map(prod -> new TarefaDTO(prod.getNome(), prod.getResponsavel(),prod.getDataEntrega())).collect(Collectors.toList());
        return ResponseEntity.ok(lista);
    }

//    @DeleteMapping("{id}")
//    public ResponseEntity<Void> remover(@PathVariable Integer id) {
//        Optional<Tarefa> tarefaOptional = service.obterPorId(id);
//
//        if(tarefaOptional.isEmpty()) {
//            return ResponseEntity.notFound().build();
//        }
//
//        service.delete(tarefaOptional.get());
//
//        return ResponseEntity.noContent().build();
//    }

    @DeleteMapping("{responsavel}")
    public ResponseEntity<Void> remover(@PathVariable String responsavel) {
        Optional<Tarefa> tarefaOptional = service.obterPorResponsavel(responsavel);

        if(tarefaOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.delete(tarefaOptional.get());

        return ResponseEntity.noContent().build();
    }

    @PutMapping("{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable Integer id, @RequestBody TarefaDTO dto) {
        var tarId = id;
        Optional<Tarefa> tarefaOptional = service.obterPorId(id);

        if(tarefaOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        var tarefa = tarefaOptional.get();
        tarefa.setNome(dto.nome());
        tarefa.setResponsavel(dto.responsavel());
        tarefa.setDataEntrega(dto.dataEntrega());

        service.atualizar(tarefa);

        return ResponseEntity.ok(tarefa);
    }


}
