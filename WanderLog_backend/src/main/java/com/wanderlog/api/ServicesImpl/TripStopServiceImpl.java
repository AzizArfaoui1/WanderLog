package com.wanderlog.api.ServicesImpl;

import com.wanderlog.api.Domain.Place;
import com.wanderlog.api.Domain.Trip;
import com.wanderlog.api.Domain.TripStop;
import com.wanderlog.api.Repositories.PlaceRepository;
import com.wanderlog.api.Repositories.TripRepository;
import com.wanderlog.api.Repositories.TripStopRepository;
import com.wanderlog.api.Services.TripStopService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class TripStopServiceImpl implements TripStopService {
    private final TripStopRepository tripStopRepository;
    private final TripRepository tripRepository;
    private final PlaceRepository placeRepository;

    public TripStopServiceImpl(TripStopRepository tripStopRepository,
                               TripRepository tripRepository,
                               PlaceRepository placeRepository) {
        this.tripStopRepository = tripStopRepository;
        this.tripRepository = tripRepository;
        this.placeRepository = placeRepository;
    }

    @Override public List<TripStop> retrieveAllTripStops() { return tripStopRepository.findAll(); }
    @Override public TripStop retrieveTripStop(Long id) { return tripStopRepository.findById(id).orElse(null); }
    @Override public TripStop addTripStop(TripStop tripStop) { return tripStopRepository.save(tripStop); }
    @Override public void removeTripStop(Long id) { tripStopRepository.deleteById(id); }
    @Override public TripStop modifyTripStop(TripStop tripStop) { return tripStopRepository.save(tripStop); }

    @Override
    public TripStop affecterTripStopAUnTrip(Long idTripStop, Long idTrip) {
        TripStop stop = trouverTripStop(idTripStop);
        Trip trip = tripRepository.findById(idTrip)
                .orElseThrow(() -> new RuntimeException("Voyage introuvable : " + idTrip));
        // TripStop est propriétaire de la relation et porte trip_id.
        stop.setTrip(trip);
        return tripStopRepository.save(stop);
    }

    @Override
    public TripStop affecterPlaceAUnTripStop(Long idTripStop, Long idPlace) {
        TripStop stop = trouverTripStop(idTripStop);
        Place place = placeRepository.findById(idPlace)
                .orElseThrow(() -> new RuntimeException("Lieu introuvable : " + idPlace));
        // La clé étrangère place_id se trouve dans trip_stop.
        stop.setPlace(place);
        return tripStopRepository.save(stop);
    }

    @Override
    public TripStop desaffecterTripStopDuTrip(Long idTripStop) {
        TripStop stop = trouverTripStop(idTripStop);
        stop.setTrip(null);
        return tripStopRepository.save(stop);
    }

    @Override
    public TripStop desaffecterPlaceDuTripStop(Long idTripStop) {
        TripStop stop = trouverTripStop(idTripStop);
        stop.setPlace(null);
        return tripStopRepository.save(stop);
    }

    private TripStop trouverTripStop(Long id) {
        return tripStopRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Étape introuvable : " + id));
    }
}
