package com.wanderlog.api.Services;

import com.wanderlog.api.DTO.Request.TripRequestDTO;
import com.wanderlog.api.DTO.Response.TripResponseDTO;
import java.util.List;

public interface TripService {
    List<TripResponseDTO> retrieveAllTrips();
    TripResponseDTO retrieveTrip(Long id);
    TripResponseDTO addTrip(TripRequestDTO trip);
    void removeTrip(Long id);
    TripResponseDTO modifyTrip(Long id, TripRequestDTO trip);
}
