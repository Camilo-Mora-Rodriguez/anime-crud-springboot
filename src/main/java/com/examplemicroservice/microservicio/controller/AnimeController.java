package com.examplemicroservice.microservicio.controller;

import com.examplemicroservice.microservicio.model.Anime;
import org.springframework.web.bind.annotation.*;
import com.examplemicroservice.microservicio.service.AnimeService;

import java.util.List;

@RestController
@RequestMapping("/api/anime")
public class AnimeController {

    private final AnimeService service;

    public AnimeController(AnimeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Anime> listar() {
        return service.listar();
    }

    @PostMapping
    public Anime agregar(@RequestBody Anime anime) {
        return service.guardar(anime);
    }

    @PutMapping("/{id}")
    public Anime actualizar(@PathVariable Long id, @RequestBody Anime anime) {
        Anime existente = service.buscarPorId(id);
        existente.setNombre(anime.getNombre());
        existente.setNocap(anime.getNocap());
        return service.guardar(existente);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

}
