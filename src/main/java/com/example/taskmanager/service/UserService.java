package com.example.taskmanager.service;

import com.example.taskmanager.model.Tarefa;
import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;
    public UserService(UserRepository repo) {this.repo = repo;}

    public List<User> getAll() {return repo.findAll();}

    public User getById(Long id){
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Usuario não encontado"));
    }

    public User create(User u){return repo.save(u);}

    public User update(Long id, User dados){
        User u = getById(id);
        u.setEmail(dados.getEmail());
        u.setNome(dados.getNome());
        return repo.save(u);
    }
    public void delete(Long id){repo.deleteById(id);}

}
