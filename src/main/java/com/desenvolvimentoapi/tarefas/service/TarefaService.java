package com.desenvolvimentoapi.tarefas.service;

import com.desenvolvimentoapi.tarefas.model.Tarefa;
import com.desenvolvimentoapi.tarefas.repository.TarefaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TarefaService {

    private TarefaRepository repository;

    public TarefaService(TarefaRepository repository) {this.repository = repository;}

    public Tarefa salvar(Tarefa tarefa) {return repository.save(tarefa);}

    public Optional<Tarefa> obterPorId(Integer id) {return repository.findById(id);}

    public Optional<Tarefa> obterPorNome(String nome) {return repository.findByNome(nome);}

    public Optional<Tarefa> obterPorResponsavel(String responsavel) {return repository.findByResponsavel(responsavel);}

    public List<Tarefa> obter(Tarefa tarefa) {return repository.findAll();}

    public void delete(Tarefa tarefa) {repository.delete(tarefa);}

    public Tarefa atualizar(Tarefa tarefa) {return repository.save(tarefa);}
}
