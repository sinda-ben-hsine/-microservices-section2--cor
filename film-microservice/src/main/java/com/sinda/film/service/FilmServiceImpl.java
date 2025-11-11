package com.sinda.film.service;

import com.sinda.film.dto.FilmDto;
import com.sinda.film.entities.Film;
import com.sinda.film.repos.FilmRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@AllArgsConstructor
@Service
public class FilmServiceImpl implements FilmService {


    private FilmRepository filmRepository;

    @Override
    public FilmDto getFilmByCode(String code) {
        Film film = filmRepository.findByFilmCode(code);
        FilmDto filmDto = new FilmDto(
                film.getId(),
                film.getFilmName(),
                film.getFilmCode()


        );
        return filmDto;
    }
}
