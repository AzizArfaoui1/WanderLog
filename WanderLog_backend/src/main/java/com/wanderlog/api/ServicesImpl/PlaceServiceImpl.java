package com.wanderlog.api.ServicesImpl;

import com.wanderlog.api.Domain.Place;
import com.wanderlog.api.Repositories.PlaceRepository;
import com.wanderlog.api.Services.PlaceService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class PlaceServiceImpl implements PlaceService {
    private final PlaceRepository placeRepository;

    @Override public List<Place> retrieveAllPlaces() { return placeRepository.findAll(); }
    @Override public Place retrievePlace(Long id) { return placeRepository.findById(id).orElse(null); }
    @Override public Place addPlace(Place place) { return placeRepository.save(place); }
    @Override public void removePlace(Long id) { placeRepository.deleteById(id); }
    @Override public Place modifyPlace(Place place) { return placeRepository.save(place); }
}
