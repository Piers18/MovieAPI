package org.example.service;

import org.example.dto.RatingDTO;
import org.example.exception.DuplicateResourceException;
import org.example.exception.ResourceNotFoundException;
import org.example.model.Movie;
import org.example.model.Rating;
import org.example.model.User;
import org.example.repository.MovieRepository;
import org.example.repository.RatingRepository;
import org.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RatingService {

    @Autowired
    private RatingRepository ratingRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MovieRepository movieRepository;

    public Rating rateMovie(RatingDTO ratingDTO) {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Movie movie = movieRepository.findById(ratingDTO.getMovieId())
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        if (ratingRepository.findByUserAndMovie(user, movie).isPresent()) {
            throw new DuplicateResourceException("Movie already rated");
        }

        Rating rating = new Rating(user, movie, ratingDTO.getRating());

        return ratingRepository.save(rating);
    }

    public void deleteRating(Long movieId) {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));
        
        Rating rating = ratingRepository.findByUserAndMovie(user, movie)
                .orElseThrow(() -> new ResourceNotFoundException("Rating not found"));

        ratingRepository.delete(rating);
    }

    public List<Rating> getMyRatings() {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return ratingRepository.findByUser(user);
    }
}
