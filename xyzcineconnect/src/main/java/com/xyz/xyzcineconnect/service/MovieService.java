package com.xyz.xyzcineconnect.service;

import com.xyz.xyzcineconnect.model.Show;

import java.util.List;

public interface MovieService {
    public List<Show> getShowsForMovieInCity(Long movieId, String city, String date);
}
