package com.examplemicroservice.microservicio.repository;

import com.examplemicroservice.microservicio.model.Anime;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnimeRepository extends JpaRepository<Anime, Long> {
}
