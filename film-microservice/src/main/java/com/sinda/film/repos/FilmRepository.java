package com.sinda.film.repos;

import com.sinda.film.entities.Film;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilmRepository extends JpaRepository<Film, Long> {
    Film findByFilmCode(String code);
}
