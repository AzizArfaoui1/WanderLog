package com.wanderlog.api.Services;

import com.wanderlog.api.DTO.Request.PlaceTranslationRequestDTO;
import com.wanderlog.api.DTO.Response.PlaceTranslationResponseDTO;
import java.util.List;

public interface PlaceTranslationService {
    List<PlaceTranslationResponseDTO> retrieveAllPlaceTranslations();
    PlaceTranslationResponseDTO retrievePlaceTranslation(Long id);
    PlaceTranslationResponseDTO addPlaceTranslation(PlaceTranslationRequestDTO translation);
    void removePlaceTranslation(Long id);
    PlaceTranslationResponseDTO modifyPlaceTranslation(Long id, PlaceTranslationRequestDTO translation);
}
