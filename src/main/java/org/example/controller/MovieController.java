package org.example.controller;

import org.example.dto.MovieDTO;
import org.example.dto.ResponseBase;
import org.example.model.Movie;
import org.example.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @PostMapping("/admin")
    public ResponseEntity<?> createMovie(@RequestBody MovieDTO movieDTO) {
        Movie movie = movieService.createMovie(movieDTO);
        return ResponseEntity.ok(new ResponseBase<>("Movie created successfully", 201, movie));
    }

    @PutMapping("/admin/{id}")
    public ResponseEntity<?> updateMovie(@PathVariable Long id, @RequestBody MovieDTO movieDTO) {
        Movie movie = movieService.updateMovie(id, movieDTO);
        return ResponseEntity.ok(new ResponseBase<>("Movie updated successfully", 200, movie));
    }

    @DeleteMapping("/admin/{id}")
    public ResponseEntity<?> deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
        return ResponseEntity.ok(new ResponseBase<>("Movie deleted successfully", 200, null));
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchMovies(@RequestParam(required = false) String name,
                                          @RequestParam(required = false) String category,
                                          @RequestParam(required = false) Integer releaseYear,
                                          Pageable pageable) {
        Page<Movie> movies = movieService.searchMovies(name, category, releaseYear, pageable);
        return ResponseEntity.ok(new ResponseBase<>("Movies retrieved successfully", 200, movies));
    }
}
