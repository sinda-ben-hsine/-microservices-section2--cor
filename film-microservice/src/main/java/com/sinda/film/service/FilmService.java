package com.sinda.film.service;

import com.sinda.film.dto.FilmDto;

public interface FilmService {
    FilmDto getFilmByCode(String code);
}
