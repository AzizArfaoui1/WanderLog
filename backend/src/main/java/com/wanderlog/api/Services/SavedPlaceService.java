package com.wanderlog.api.Services;

import com.wanderlog.api.DTO.Request.SavedPlaceRequestDTO;
import com.wanderlog.api.DTO.Response.SavedPlaceResponseDTO;
import java.util.List;

public interface SavedPlaceService {
    List<SavedPlaceResponseDTO> retrieveAllSavedPlaces();
    SavedPlaceResponseDTO retrieveSavedPlace(Long id);
    SavedPlaceResponseDTO addSavedPlace(SavedPlaceRequestDTO savedPlace);
    void removeSavedPlace(Long id);
    SavedPlaceResponseDTO modifySavedPlace(Long id, SavedPlaceRequestDTO savedPlace);
}
