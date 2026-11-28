package com.wanderlog.api.Services;

import com.wanderlog.api.Domain.Trip;
import java.util.List;

public interface TripService {
    List<Trip> retrieveAllTrips();
    Trip retrieveTrip(Long id);
    Trip addTrip(Trip trip);
    void removeTrip(Long id);
    Trip modifyTrip(Trip trip);
}
