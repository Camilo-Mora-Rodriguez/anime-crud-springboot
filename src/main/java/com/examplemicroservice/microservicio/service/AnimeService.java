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

    public Anime guardar(Anime nombre) {

        if (nombre == null) {
            throw new IllegalArgumentException("El nombre no puede ser nulo");
        }

        return repo.save(nombre);
    }

    public Anime buscarPorId(Long id) {

        if (id == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }

        return repo.findById(id).
                orElseThrow(() -> new RuntimeException("Anime no encontrado"));
    }

    public void eliminar(Long id) {

        if (id == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }

        repo.deleteById(id);
    }
}

