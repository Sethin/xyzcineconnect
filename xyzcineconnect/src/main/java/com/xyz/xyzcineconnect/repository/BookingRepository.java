package com.xyz.xyzcineconnect.repository;


import com.xyz.xyzcineconnect.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}