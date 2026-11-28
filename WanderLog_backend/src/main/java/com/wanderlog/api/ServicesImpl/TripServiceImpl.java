package com.wanderlog.api.ServicesImpl;

import com.wanderlog.api.Domain.Trip;
import com.wanderlog.api.Repositories.TripRepository;
import com.wanderlog.api.Services.TripService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class TripServiceImpl implements TripService {
    private final TripRepository tripRepository;

    @Override public List<Trip> retrieveAllTrips() { return tripRepository.findAll(); }
    @Override public Trip retrieveTrip(Long id) { return tripRepository.findById(id).orElse(null); }
    @Override public Trip addTrip(Trip trip) { return tripRepository.save(trip); }
    @Override public void removeTrip(Long id) { tripRepository.deleteById(id); }
    @Override public Trip modifyTrip(Trip trip) { return tripRepository.save(trip); }
}
