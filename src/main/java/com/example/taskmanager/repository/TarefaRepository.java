package com.example.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.taskmanager.model.Tarefa;

public interface TarefaRepository extends JpaRepository <Tarefa, Long> {}