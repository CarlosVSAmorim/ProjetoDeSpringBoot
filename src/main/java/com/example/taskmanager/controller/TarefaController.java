package com.example.taskmanager.controller;

import com.example.taskmanager.model.Tarefa;
import com.example.taskmanager.service.TarefaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/tarefas")

public class TarefaController {
    private final TarefaService service;
    public TarefaController(TarefaService service) {this.service = service;}

    @GetMapping
    public List<Tarefa> list (){return service.getAll();}

    @GetMapping("/{id}")
    public Tarefa get(@PathVariable Long id){return service.getById(id);}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tarefa create(@Valid @RequestBody Tarefa t){return service.create(t);}

    @PutMapping("/{id}")
    public Tarefa update(@PathVariable Long id,@Valid @RequestBody Tarefa t){
        return service.update(id, t);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){service.delete(id);}
}
