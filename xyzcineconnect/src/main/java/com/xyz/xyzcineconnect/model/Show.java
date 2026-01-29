package com.xyz.xyzcineconnect.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalTime;

@Entity
@Data
public class Show {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalTime showTime;
    private int availableSeats;
    private Long theatreId;

    @ManyToOne
    private Movie movie;

    @ManyToOne
    private Theatre theatre;

}