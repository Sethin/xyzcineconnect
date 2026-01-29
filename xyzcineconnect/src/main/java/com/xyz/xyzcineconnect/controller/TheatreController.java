package com.xyz.xyzcineconnect.controller;

import com.xyz.xyzcineconnect.model.Show;
import com.xyz.xyzcineconnect.model.Theatre;
import com.xyz.xyzcineconnect.service.ShowService;
import com.xyz.xyzcineconnect.service.TheatreService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/theatres")
public class TheatreController {

    @Autowired
    private TheatreService theatreService;

    @Autowired
    private ShowService showService;

    @PostMapping
    public ResponseEntity<Theatre> addTheatre(@RequestBody Theatre theatre) {
        Theatre savedTheatre = theatreService.addTheatre(theatre);
        return new ResponseEntity<>(savedTheatre, HttpStatus.CREATED); // Return 201 status
    }

    @PutMapping("/{theatreId}")
    public ResponseEntity<Theatre> updateTheatre(@PathVariable Long theatreId, @RequestBody Theatre theatre) {
        Theatre updatedTheatre = theatreService.updateTheatre(theatreId, theatre.getName(), theatre.getAddress());
        return new ResponseEntity<>(updatedTheatre, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Theatre>> getTheatresByCity(@RequestParam String city) {
        List<Theatre> theatres = theatreService.getTheatresByCity(city);
        return new ResponseEntity<>(theatres, HttpStatus.OK);
    }


    @PostMapping("/{theatreId}/shows")
    public ResponseEntity<Show> addShow(@PathVariable Long theatreId, @RequestBody Show show) {
        show.setTheatreId(theatreId); // Set the theatre ID in the show object
        Show addedShow = showService.addShow(show);
        return new ResponseEntity<>(addedShow, HttpStatus.CREATED);
    }


    @PutMapping("/shows/{showId}")
    public ResponseEntity<Show> updateShow(@PathVariable Long showId, @RequestBody Show show) {
        Show updatedShow = showService.updateShow(showId, show.getShowTime(), show.getAvailableSeats());
        return new ResponseEntity<>(updatedShow, HttpStatus.OK);
    }


    @DeleteMapping("/shows/{showId}")
    public ResponseEntity<String> deleteShow(@PathVariable Long showId) {
        showService.deleteShow(showId);
        return new ResponseEntity<>("Show deleted successfully.", HttpStatus.OK);
    }
}