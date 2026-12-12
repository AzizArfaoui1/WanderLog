package com.wanderlog.api.Controllers;

import com.wanderlog.api.DTO.Request.TripStopRequestDTO;
import com.wanderlog.api.DTO.Response.TripStopResponseDTO;
import com.wanderlog.api.Services.TripStopService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/trip-stops")
public class TripStopController {
    private final TripStopService service;

    @GetMapping
    public List<TripStopResponseDTO> retrieveAll() {
        return service.retrieveAllTripStops();
    }

    @GetMapping("/{id}")
    public TripStopResponseDTO retrieve(@PathVariable Long id) {
        return service.retrieveTripStop(id);
    }

    @PostMapping
    public TripStopResponseDTO add(@RequestBody TripStopRequestDTO request) {
        return service.addTripStop(request);
    }

    @PutMapping("/{id}")
    public TripStopResponseDTO modify(@PathVariable Long id, @RequestBody TripStopRequestDTO request) {
        return service.modifyTripStop(id, request);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        service.removeTripStop(id);
    }

    @PutMapping("/{stopId}/trip/{tripId}")
    public TripStopResponseDTO affectTrip(@PathVariable Long stopId, @PathVariable Long tripId) {
        return service.affecterTripStopAUnTrip(stopId, tripId);
    }

    @PutMapping("/{stopId}/place/{placeId}")
    public TripStopResponseDTO affectPlace(@PathVariable Long stopId, @PathVariable Long placeId) {
        return service.affecterPlaceAUnTripStop(stopId, placeId);
    }

    @DeleteMapping("/{stopId}/trip")
    public TripStopResponseDTO detachTrip(@PathVariable Long stopId) {
        return service.desaffecterTripStopDuTrip(stopId);
    }

    @DeleteMapping("/{stopId}/place")
    public TripStopResponseDTO detachPlace(@PathVariable Long stopId) {
        return service.desaffecterPlaceDuTripStop(stopId);
    }
}
