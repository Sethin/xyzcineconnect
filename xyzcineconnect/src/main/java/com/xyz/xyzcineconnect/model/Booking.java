package com.xyz.xyzcineconnect.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Show show;

    private String customerId;
    private String seatIds;
    private String status;
    private double totalAmount;

}