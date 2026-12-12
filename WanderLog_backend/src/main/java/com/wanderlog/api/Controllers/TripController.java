package com.wanderlog.api.Controllers;

import com.wanderlog.api.DTO.Request.TripRequestDTO;
import com.wanderlog.api.DTO.Response.TripResponseDTO;
import com.wanderlog.api.Services.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/trips")
public class TripController {
    private final TripService service;

    @GetMapping
    public List<TripResponseDTO> retrieveAll() {
        return service.retrieveAllTrips();
    }

    @GetMapping("/{id}")
    public TripResponseDTO retrieve(@PathVariable Long id) {
        return service.retrieveTrip(id);
    }

    @PostMapping
    public TripResponseDTO add(@RequestBody TripRequestDTO request) {
        return service.addTrip(request);
    }

    @PutMapping("/{id}")
    public TripResponseDTO modify(@PathVariable Long id, @RequestBody TripRequestDTO request) {
        return service.modifyTrip(id, request);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        service.removeTrip(id);
    }
}