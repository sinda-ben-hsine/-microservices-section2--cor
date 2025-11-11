package com.sinda.film.restControllers;

import com.sinda.film.dto.FilmDto;
import com.sinda.film.service.FilmService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/films")
@AllArgsConstructor

public class FilmController {
    private FilmService filmService;
    @GetMapping("{code}")
    public ResponseEntity<FilmDto> getFilmByCode(@PathVariable("code")
                                                      String code )
    {
        return new ResponseEntity<FilmDto>(
                filmService.getFilmByCode(code),
                HttpStatus.OK);
    }

}
