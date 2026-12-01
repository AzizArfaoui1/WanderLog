package com.wanderlog.api.Services;

import com.wanderlog.api.DTO.Request.PlaceRequestDTO;
import com.wanderlog.api.DTO.Response.PlaceResponseDTO;
import java.util.List;

public interface PlaceService {
    List<PlaceResponseDTO> retrieveAllPlaces();
    PlaceResponseDTO retrievePlace(Long id);
    PlaceResponseDTO addPlace(PlaceRequestDTO place);
    void removePlace(Long id);
    PlaceResponseDTO modifyPlace(Long id, PlaceRequestDTO place);
}
