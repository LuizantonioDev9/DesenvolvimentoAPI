package com.desenvolvimentoapi.tarefas.controller.dto;

import com.desenvolvimentoapi.tarefas.model.Tarefa;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public record TarefaDTO(String nome, String responsavel, @JsonFormat(pattern = "dd/MM/yyyy") LocalDate dataEntrega) {

    public Tarefa mapearTarefa() {
        Tarefa tar = new Tarefa();
        tar.setNome(this.nome);
        tar.setResponsavel(this.responsavel);
        tar.setDataEntrega(this.dataEntrega);
        return tar;
    }

}
