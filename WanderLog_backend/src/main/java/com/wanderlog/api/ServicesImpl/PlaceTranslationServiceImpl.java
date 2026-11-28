package com.wanderlog.api.ServicesImpl;

import com.wanderlog.api.Domain.PlaceTranslation;
import com.wanderlog.api.Repositories.PlaceTranslationRepository;
import com.wanderlog.api.Services.PlaceTranslationService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class PlaceTranslationServiceImpl implements PlaceTranslationService {
    private final PlaceTranslationRepository placeTranslationRepository;

    @Override public List<PlaceTranslation> retrieveAllPlaceTranslations() { return placeTranslationRepository.findAll(); }
    @Override public PlaceTranslation retrievePlaceTranslation(Long id) { return placeTranslationRepository.findById(id).orElse(null); }
    @Override public PlaceTranslation addPlaceTranslation(PlaceTranslation translation) { return placeTranslationRepository.save(translation); }
    @Override public void removePlaceTranslation(Long id) { placeTranslationRepository.deleteById(id); }
    @Override public PlaceTranslation modifyPlaceTranslation(PlaceTranslation translation) { return placeTranslationRepository.save(translation); }
}
