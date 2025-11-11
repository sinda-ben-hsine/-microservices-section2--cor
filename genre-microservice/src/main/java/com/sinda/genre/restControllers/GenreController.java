package com.sinda.genre.restControllers;
import com.sinda.genre.dto.GenreDto;
import com.sinda.genre.service.Genreservice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.AllArgsConstructor;
@RestController
@RequestMapping("/api/genres")
@AllArgsConstructor

public class GenreController {
    private Genreservice genresService;
    @GetMapping("{id}")
    public ResponseEntity<GenreDto> getGenreById(@PathVariable("id")
                                                     Long id )
    {
        return new ResponseEntity<GenreDto>(
                genresService.getGenreById(id), HttpStatus.OK);
    }
}
