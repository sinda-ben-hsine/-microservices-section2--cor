package com.sinda.genre;

import com.sinda.genre.dto.GenreDto;
import com.sinda.genre.entities.Genre;
import com.sinda.genre.repos.GenreRepository;
import com.sinda.genre.service.Genreservice;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class GenreServiceImpl implements Genreservice {
    private GenreRepository genreRepository;

    @Override
    public GenreDto getGenreById(Long id) {
        Genre genre = genreRepository.findById(id).get();
        return new GenreDto(
                genre.getId(),
                genre.getName());
    }
}
