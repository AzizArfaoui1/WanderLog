package com.wanderlog.api.Services;

import com.wanderlog.api.Domain.TripStop;

public interface TripStopService {
    TripStop affecterTripStopAUnTrip(Long idTripStop, Long idTrip);
    TripStop affecterPlaceAUnTripStop(Long idTripStop, Long idPlace);
    TripStop desaffecterTripStopDuTrip(Long idTripStop);
    TripStop desaffecterPlaceDuTripStop(Long idTripStop);
}
