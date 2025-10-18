package org.lldpractice.services;

import org.lldpractice.models.Movie;
import org.lldpractice.repositories.MovieRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieServiceImpl implements IMovieService{

    private MovieRepo movieRepo;

    public MovieServiceImpl(MovieRepo movieRepo) {
        this.movieRepo  = movieRepo;
    }

    @Override
    public List<Movie> getAllMovie() {
        return this.movieRepo.findAll();
    }

    @Override
    public Optional<Movie> getMovieById(long id) {
        return this.movieRepo.findById(id);
    }
}
