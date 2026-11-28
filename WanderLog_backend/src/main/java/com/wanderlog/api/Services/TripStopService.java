package com.wanderlog.api.Services;

import com.wanderlog.api.Domain.TripStop;
import java.util.List;

public interface TripStopService {
    List<TripStop> retrieveAllTripStops();
    TripStop retrieveTripStop(Long id);
    TripStop addTripStop(TripStop tripStop);
    void removeTripStop(Long id);
    TripStop modifyTripStop(TripStop tripStop);
    TripStop affecterTripStopAUnTrip(Long idTripStop, Long idTrip);
    TripStop affecterPlaceAUnTripStop(Long idTripStop, Long idPlace);
    TripStop desaffecterTripStopDuTrip(Long idTripStop);
    TripStop desaffecterPlaceDuTripStop(Long idTripStop);
}
