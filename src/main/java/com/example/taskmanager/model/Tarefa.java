package com.example.taskmanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity
@Table(name = "Tarefas")

public class Tarefa {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Titulo é Obrigatório")
    @Size(max = 100)
    private String titulo;

    @Size(max = 100000)
    private String descricao;

    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDENTE;

    private LocalDateTime dataCriacao = LocalDateTime.now();

    public enum Status {PENDENTE, EM_ANDAMENTO, CONCLUIDA, CANCELADO}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDateTime getDataCriancao() {
        return dataCriacao;
    }

    public void setDataCriancao(LocalDateTime dataCriancao) {
        this.dataCriacao = dataCriancao;
    }
}
