package com.wanderlog.api.Services;

import com.wanderlog.api.Domain.SavedPlace;
import java.util.List;

public interface SavedPlaceService {
    List<SavedPlace> retrieveAllSavedPlaces();
    SavedPlace retrieveSavedPlace(Long id);
    SavedPlace addSavedPlace(SavedPlace savedPlace);
    void removeSavedPlace(Long id);
    SavedPlace modifySavedPlace(SavedPlace savedPlace);
}
