package com.xyz.xyzcineconnect.service;

import com.xyz.xyzcineconnect.model.Show;

import java.time.LocalTime;
import java.util.List;

public interface ShowService {

    /**
     * Retrieves all shows for a given movie and theatre.
     *
     * @param movieId   the ID of the movie
     * @param theatreId the ID of the theatre
     * @return a list of shows for the specified movie and theatre
     */
    List<Show> getShowsByMovieAndTheatre(Long movieId, Long theatreId);

    /**
     * Adds a new show to the system.
     *
     * @param show the Show object to be added
     * @return the newly added Show
     */
    Show addShow(Show show);

    /**
     * Updates the details of an existing show by its ID.
     *
     * @param showId        the ID of the show to update
     * @param newTime       the new time of the show
     * @param availableSeats the updated number of available seats for the show
     * @return the updated Show
     */
    Show updateShow(Long showId, LocalTime newTime, int availableSeats);

    /**
     * Deletes a show entry by its ID.
     *
     * @param showId the ID of the show to be deleted
     */
    void deleteShow(Long showId);
}