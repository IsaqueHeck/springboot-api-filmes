package com.isaque.primeiro_spring.controller;

import com.isaque.primeiro_spring.model.Filme;
import com.isaque.primeiro_spring.service.FilmeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class FilmeController {

    private final FilmeService service;

    public FilmeController(FilmeService service) {
        this.service = service;
    }

    @PostMapping("/filmes")
    public Filme cadastrarFilme(@RequestBody Filme filme) {
        return service.adicionarFilme(filme);
    }

    @GetMapping("/filmes")
    public List<Filme> listarFilmes() {
        return service.listarFilmes();
    }

    @GetMapping("/filmes/{id}")
    public Filme buscarPorId(@PathVariable int id) {
        return service.buscarPorId(id);
    }

    @DeleteMapping("/filmes/{id}")
    public void removerPorId(@PathVariable int id) {
        service.removerPorId(id);
    }

    @PutMapping("/filmes/{id}")
    public void atualizar(@PathVariable int id, @RequestBody Filme filme) {
        service.atualizar(id, filme);
    }

}
