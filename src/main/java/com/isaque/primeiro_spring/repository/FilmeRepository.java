package com.isaque.primeiro_spring.repository;

import com.isaque.primeiro_spring.model.Filme;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class FilmeRepository {
    private List<Filme> filmes = new ArrayList<>();

    public void salvar(Filme filme) {
        filmes.add(filme);
    }

    public List<Filme> listarTodos() {
      return filmes;
    }

    public Filme buscarPorId(int id) {
     for(Filme filme : filmes) {
         if(filme.getId() == id) {
             return filme;
         }
     }
     return null;
    }

    public void removerPorId(int id) {

        Filme filmeParaRemover = null;

        for(Filme filme : filmes) {
            if(filme.getId() == id) {
                filmeParaRemover = filme;
            }
        }
        filmes.remove(filmeParaRemover);
    }

    public void atualizar(int id, Filme filmeAtualizado) {
        for(Filme filme : filmes) {
            if(filme.getId() == id) {
                filme.setTitulo(filmeAtualizado.getTitulo());
                filme.setGenero(filmeAtualizado.getGenero());

                return;
            }
        }
    }
}
