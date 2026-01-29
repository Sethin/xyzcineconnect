package com.xyz.xyzcineconnect.service.impl;


import com.xyz.xyzcineconnect.model.Booking;
import com.xyz.xyzcineconnect.model.Show;
import com.xyz.xyzcineconnect.repository.BookingRepository;
import com.xyz.xyzcineconnect.repository.ShowRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingServiceImpl implements com.xyz.xyzcineconnect.service.impl.BookingService {

    private final BookingRepository bookingRepository;
    private final ShowRepository showRepository;

    public BookingServiceImpl(BookingRepository bookingRepository, ShowRepository showRepository) {
        this.bookingRepository = bookingRepository;
        this.showRepository = showRepository;
    }

    @Transactional
    public Booking bookTickets(Long showId, String customerId, String seatIds, double totalAmount) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Show not found"));

        // Update available seats
        int seatsToBook = seatIds.split(",").length;
        if (show.getAvailableSeats() < seatsToBook) {
            throw new RuntimeException("Not enough seats available");
        }
        show.setAvailableSeats(show.getAvailableSeats() - seatsToBook);
        showRepository.save(show);

        // Save booking
        Booking booking = new Booking();
        booking.setShow(show);
        booking.setCustomerId(customerId);
        booking.setSeatIds(seatIds);
        booking.setStatus("CONFIRMED");
        booking.setTotalAmount(totalAmount);
        return bookingRepository.save(booking);
    }
}