package org.example.controller;

import org.example.dto.RatingDTO;
import org.example.dto.ResponseBase;
import org.example.model.Rating;
import org.example.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @PostMapping
    public ResponseEntity<?> rateMovie(@RequestBody RatingDTO ratingDTO) {
        Rating rating = ratingService.rateMovie(ratingDTO);
        return ResponseEntity.ok(new ResponseBase<>("Movie rated successfully", 201, rating));
    }

    @DeleteMapping("/{movieId}")
    public ResponseEntity<?> deleteRating(@PathVariable Long movieId) {
        ratingService.deleteRating(movieId);
        return ResponseEntity.ok(new ResponseBase<>("Rating deleted successfully", 200, null));
    }

    @GetMapping("/my-ratings")
    public ResponseEntity<?> getMyRatings() {
        List<Rating> ratings = ratingService.getMyRatings();
        return ResponseEntity.ok(new ResponseBase<>("Ratings retrieved successfully", 200, ratings));
    }
}
