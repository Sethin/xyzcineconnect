package com.xyz.xyzcineconnect.repository;

import com.xyz.xyzcineconnect.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {
    List<Show> findByMovieIdAndTheatreCityAndTimeBetween(Long movieId, String city, String dateStart, String dateEnd);
}