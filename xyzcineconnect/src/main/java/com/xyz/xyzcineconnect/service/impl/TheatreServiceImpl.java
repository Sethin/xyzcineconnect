package com.xyz.xyzcineconnect.service.impl;

import com.xyz.xyzcineconnect.model.Theatre;
import com.xyz.xyzcineconnect.repository.TheatreRepository;
import com.xyz.xyzcineconnect.service.TheatreService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheatreServiceImpl implements TheatreService {

    private final TheatreRepository theatreRepository;

    public TheatreServiceImpl(TheatreRepository theatreRepository) {
        this.theatreRepository = theatreRepository;
    }

    @Override
    public Theatre addTheatre(Theatre theatre) {
        return theatreRepository.save(theatre);
    }

    @Override
    public List<Theatre> getTheatresByCity(String city) {
        return theatreRepository.findAll().stream()
                .filter(theatre -> theatre.getCity().equalsIgnoreCase(city))
                .toList();
    }

    @Override
    public Theatre updateTheatre(Long theatreId, String name, String address) {
        Theatre theatre = theatreRepository.findById(theatreId)
                .orElseThrow(() -> new RuntimeException("Theatre not found"));
        theatre.setName(name);
        theatre.setAddress(address);
        return theatreRepository.save(theatre);
    }

    @Override
    public void deleteTheatre(Long theatreId) {
        theatreRepository.deleteById(theatreId);
    }
}