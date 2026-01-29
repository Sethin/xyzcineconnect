package com.xyz.xyzcineconnect.service.impl;

import com.xyz.xyzcineconnect.model.Show;
import com.xyz.xyzcineconnect.repository.ShowRepository;
import com.xyz.xyzcineconnect.service.MovieService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {

    private final ShowRepository showRepository;

    public MovieServiceImpl(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    public List<Show> getShowsForMovieInCity(Long movieId, String city, String date) {
        String start = date + "T00:00:00"; // Start of the day
        String end = date + "T23:59:59";   // End of the day
        return showRepository.findByMovieIdAndTheatreCityAndTimeBetween(movieId, city, start, end);
    }
}