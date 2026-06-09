package com.isaque.primeiro_spring.service;

import com.isaque.primeiro_spring.exception.FilmeNaoEncontradoException;
import com.isaque.primeiro_spring.model.Filme;
import com.isaque.primeiro_spring.repository.FilmeRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FilmeService {

    private final FilmeRepository repository;

    public FilmeService(FilmeRepository repository) {
        this.repository = repository;
    }


    public Filme adicionarFilme(Filme filme) {
       repository.salvar(filme);
       return filme;
    }

    public List<Filme> listarFilmes() {
        return repository.listarTodos();
    }

    public Filme buscarPorId(int id) {

        Filme filme = repository.buscarPorId(id);

        if(filme == null) {
            throw new FilmeNaoEncontradoException(
                    "Filme não encontrado com id: " + id
            );
        }
        return filme;
    }

    public void removerPorId(int id) {
        Filme filme = repository.buscarPorId(id);
        if(filme == null) {
            throw new FilmeNaoEncontradoException(
                    "Filme não encontrado com id: " + id
            );
        }
        repository.removerPorId(id);
    }

    public void atualizar(int id, Filme filmeAtualizado) {
        Filme filme = repository.buscarPorId(id);
        if(filme == null) {
            throw new FilmeNaoEncontradoException(
                    "Filme não encontrado com o id: " + id
            );
        }
        repository.atualizar(id, filmeAtualizado);
    }
}
