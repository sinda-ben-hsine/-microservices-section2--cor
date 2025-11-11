package com.sinda.film;

import com.sinda.film.entities.Film;
import com.sinda.film.repos.FilmRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FilmMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(FilmMicroserviceApplication.class, args);
    }


    @Bean
    CommandLineRunner commandLineRunner(FilmRepository filmRepository) {
        return args -> {
            filmRepository.save(Film.builder()
                    .filmName("Mission impossible")
                    .filmCode("MI")
                    .build());
            filmRepository.save(Film.builder()
                    .filmName("Harry potter")
                    .filmCode("HP")
                    .build());
        };
    }
}
