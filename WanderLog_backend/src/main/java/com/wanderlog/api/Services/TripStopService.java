package com.wanderlog.api.Services;

import com.wanderlog.api.DTO.Request.TripStopRequestDTO;
import com.wanderlog.api.DTO.Response.TripStopResponseDTO;
import java.util.List;

public interface TripStopService {
    List<TripStopResponseDTO> retrieveAllTripStops();
    TripStopResponseDTO retrieveTripStop(Long id);
    TripStopResponseDTO addTripStop(TripStopRequestDTO tripStop);
    void removeTripStop(Long id);
    TripStopResponseDTO modifyTripStop(Long id, TripStopRequestDTO tripStop);
    TripStopResponseDTO affecterTripStopAUnTrip(Long idTripStop, Long idTrip);
    TripStopResponseDTO affecterPlaceAUnTripStop(Long idTripStop, Long idPlace);
    TripStopResponseDTO desaffecterTripStopDuTrip(Long idTripStop);
    TripStopResponseDTO desaffecterPlaceDuTripStop(Long idTripStop);
}
