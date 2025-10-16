package org.example.repository;

import org.example.model.Movie;
import org.example.model.Rating;
import org.example.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {
    List<Rating> findByUser(User user);
    Optional<Rating> findByUserAndMovie(User user, Movie movie);
}
