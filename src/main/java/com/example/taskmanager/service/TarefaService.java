package com.example.taskmanager.service;

import com.example.taskmanager.model.Tarefa;
import com.example.taskmanager.repository.TarefaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository repo;
    public TarefaService(TarefaRepository repo) {this.repo = repo;}

    public List<Tarefa> getAll() {return repo.findAll();}

    public Tarefa getById(Long id){
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Tarefa não encontrada"));
    }

    public Tarefa create(Tarefa t) {return repo.save(t);}

    public Tarefa update(Long id, Tarefa dados) {
        Tarefa t = getById(id);
        t.setTitulo(dados.getTitulo());
        t.setDescricao(dados.getDescricao());
        t.setStatus(dados.getStatus());
        return repo.save(t);
    }


    public void delete(Long id){ repo.deleteById(id);}
}
