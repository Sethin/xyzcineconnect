package com.xyz.xyzcineconnect.model.request;

import lombok.Data;

import java.util.List;
@Data
public class BookingRequest {
    private Long showId;
    private String customerId;
    private List<String> seatIds;
    private double totalAmount;
}
