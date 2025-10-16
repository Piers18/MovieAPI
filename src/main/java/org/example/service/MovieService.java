package org.example.service;

import org.example.dto.MovieDTO;
import org.example.exception.ResourceNotFoundException;
import org.example.model.Category;
import org.example.model.Movie;
import org.example.model.User;
import org.example.repository.CategoryRepository;
import org.example.repository.MovieRepository;
import org.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private UserRepository userRepository;

    public Movie createMovie(MovieDTO movieDTO) {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Category category = categoryRepository.findById(movieDTO.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        Movie movie = new Movie(movieDTO.getName(), movieDTO.getReleaseYear(), movieDTO.getSynopsis(), category, user);

        return movieRepository.save(movie);
    }

    public Movie updateMovie(Long id, MovieDTO movieDTO) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        Category category = categoryRepository.findById(movieDTO.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        movie.setName(movieDTO.getName());
        movie.setReleaseYear(movieDTO.getReleaseYear());
        movie.setSynopsis(movieDTO.getSynopsis());
        movie.setCategory(category);

        return movieRepository.save(movie);
    }

    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }

    public Page<Movie> searchMovies(String name, String category, Integer releaseYear, Pageable pageable) {
        return movieRepository.searchMovies(name, category, releaseYear, pageable);
    }
}
