package com.xyz.xyzcineconnect.controller;


import com.xyz.xyzcineconnect.model.Show;
import com.xyz.xyzcineconnect.service.MovieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/{movieId}/theatres")
    public ResponseEntity<List<Show>> getTheatresForMovie(
            @PathVariable Long movieId,
            @RequestParam String city,
            @RequestParam String date) {
        List<Show> shows = movieService.getShowsForMovieInCity(movieId, city, date);
        return ResponseEntity.ok(shows);
    }
}