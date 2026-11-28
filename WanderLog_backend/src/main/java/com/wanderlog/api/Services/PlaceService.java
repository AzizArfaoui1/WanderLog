package com.wanderlog.api.Services;

import com.wanderlog.api.Domain.Place;
import java.util.List;

public interface PlaceService {
    List<Place> retrieveAllPlaces();
    Place retrievePlace(Long id);
    Place addPlace(Place place);
    void removePlace(Long id);
    Place modifyPlace(Place place);
}
