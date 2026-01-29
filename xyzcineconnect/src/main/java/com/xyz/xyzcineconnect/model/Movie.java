package com.xyz.xyzcineconnect.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String language;
    private String genre;

    @OneToMany(mappedBy = "movie")
    private List<Show> shows;

    // Getters and Setters
}