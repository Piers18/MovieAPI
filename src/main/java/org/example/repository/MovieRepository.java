package org.example.repository;

import org.example.model.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    @Query("SELECT m FROM Movie m WHERE " +
            "(:name IS NULL OR m.name LIKE %:name%) AND " +
            "(:category IS NULL OR m.category.name = :category) AND " +
            "(:releaseYear IS NULL OR m.releaseYear = :releaseYear)")
    Page<Movie> searchMovies(@Param("name") String name,
                             @Param("category") String category,
                             @Param("releaseYear") Integer releaseYear,
                             Pageable pageable);
}
