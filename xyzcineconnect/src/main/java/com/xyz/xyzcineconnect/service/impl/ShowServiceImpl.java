package com.xyz.xyzcineconnect.service;

import com.xyz.xyzcineconnect.model.Show;
import com.xyz.xyzcineconnect.repository.ShowRepository;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;

@Service
public class ShowServiceImpl implements ShowService {

    private final ShowRepository showRepository;

    public ShowServiceImpl(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    @Override
    public List<Show> getShowsByMovieAndTheatre(Long movieId, Long theatreId) {
        return showRepository.findAll().stream()
                .filter(show -> show.getMovie().getId().equals(movieId) &&
                                show.getTheatre().getId().equals(theatreId))
                .toList();
    }

    @Override
    public Show addShow(Show show) {
        return showRepository.save(show);
    }

    @Override
    public Show updateShow(Long showId, LocalTime time, int availableSeats) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Show not found"));
        show.setTime(time);
        show.setAvailableSeats(availableSeats);
        return showRepository.save(show);
    }

    @Override
    public void deleteShow(Long showId) {
        showRepository.deleteById(showId);
    }
}