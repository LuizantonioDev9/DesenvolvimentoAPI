package com.desenvolvimentoapi.tarefas.repository;

import com.desenvolvimentoapi.tarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TarefaRepository extends JpaRepository<Tarefa, Integer> {
    Optional<Tarefa> findByResponsavel(String responsavel);
    Optional<Tarefa> findByNome(String nome);
}
