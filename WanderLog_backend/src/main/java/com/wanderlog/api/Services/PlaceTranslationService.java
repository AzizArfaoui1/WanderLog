package com.wanderlog.api.Services;

import com.wanderlog.api.Domain.PlaceTranslation;
import java.util.List;

public interface PlaceTranslationService {
    List<PlaceTranslation> retrieveAllPlaceTranslations();
    PlaceTranslation retrievePlaceTranslation(Long id);
    PlaceTranslation addPlaceTranslation(PlaceTranslation translation);
    void removePlaceTranslation(Long id);
    PlaceTranslation modifyPlaceTranslation(PlaceTranslation translation);
}
