package org.lldpractice.services;

import org.lldpractice.models.Movie;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface IMovieService {
    List<Movie> getAllMovie();
    Optional<Movie> getMovieById(long id);
}
