package com.example.exercicio_games_web.service;

import com.example.exercicio_games_web.model.UsuarioGamer;
import com.example.exercicio_games_web.repository.UsuarioGamerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioGamerService {

    private final UsuarioGamerRepository repository;

    public List<UsuarioGamer> listarTodos() {
        return repository.findAll();
    }

    public UsuarioGamer buscarPorId(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public UsuarioGamer salvar(UsuarioGamer usuario) {
        return repository.save(usuario);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}