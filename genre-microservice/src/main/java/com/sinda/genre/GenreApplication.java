package com.sinda.genre;

import com.sinda.genre.entities.Genre;
import com.sinda.genre.repos.GenreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GenreApplication {

    public static void main(String[] args) {
        SpringApplication.run(GenreApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(GenreRepository teacherRepository, GenreRepository genreRepository) {
        return args -> {
            genreRepository.save(Genre.builder()
                    .name("Romantique")
                    .build());

        };
    }
}
