package com.xyz.xyzcineconnect.service;

import com.xyz.xyzcineconnect.model.Theatre;

import java.util.List;

public interface TheatreService {

    /**
     * Adds a new theatre to the system.
     *
     * @param theatre the Theatre object to be added
     * @return the added Theatre
     */
    Theatre addTheatre(Theatre theatre);

    /**
     * Retrieves all theatres in a specific city.
     *
     * @param city the city for which theatres need to be retrieved
     * @return a list of theatres in the specified city
     */
    List<Theatre> getTheatresByCity(String city);

    /**
     * Updates details of an existing theatre by its ID.
     *
     * @param theatreId the ID of the theatre to update
     * @param name      the new name for the theatre
     * @param address   the updated address for the theatre
     * @return the updated Theatre
     */
    Theatre updateTheatre(Long theatreId, String name, String address);

    /**
     * Deletes a theatre entry by its ID.
     *
     * @param theatreId the ID of the theatre to be deleted
     */
    void deleteTheatre(Long theatreId);
}