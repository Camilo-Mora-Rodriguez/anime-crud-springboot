package com.examplemicroservice.microservicio.service;

import com.examplemicroservice.microservicio.model.Anime;
import org.springframework.stereotype.Service;
import com.examplemicroservice.microservicio.repository.AnimeRepository;

import java.util.List;

@Service
public class AnimeService {

    private final AnimeRepository repo;

    public AnimeService(AnimeRepository repo) {
        this.repo = repo;
    }

    public List<Anime> listar() {
        return repo.findAll();
    }

    public Anime guardar(Anime anime) {
        return repo.save(anime);
    }

    public Anime buscarPorId(Long id) {
        return repo.findById(id).
                orElseThrow(() -> new RuntimeException("Anime no encontrado"));
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
