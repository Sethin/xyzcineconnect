package com.xyz.xyzcineconnect.service.impl;

import com.xyz.xyzcineconnect.model.Booking;
import com.xyz.xyzcineconnect.model.Theatre;

import java.util.List;

public interface BookingService {
    public Booking bookTickets(Long showId, String customerId, String seatIds, double totalAmount) ;

    interface TheatreService {
        /**
         * Adds a new theatre.
         *
         * @param theatre the Theatre to be added
         * @return the added Theatre
         */
        Theatre addTheatre(Theatre theatre);

        /**
         * Retrieves all theatres by city.
         *
         * @param city the city to search for theatres
         * @return a list of theatres in that city
         */
        List<Theatre> getTheatresByCity(String city);

        /**
         * Updates details of an existing theatre.
         *
         * @param theatreId the ID of the theatre to update
         * @param name      the new name of the theatre
         * @param address   the new address of the theatre
         * @return the updated Theatre
         */
        Theatre updateTheatre(Long theatreId, String name, String address);

        /**
         * Deletes a theatre by its ID.
         *
         * @param theatreId the ID of the theatre to delete
         */
        void deleteTheatre(Long theatreId);
    }
}
