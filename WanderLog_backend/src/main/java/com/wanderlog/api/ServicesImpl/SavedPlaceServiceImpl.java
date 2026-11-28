package com.wanderlog.api.ServicesImpl;

import com.wanderlog.api.Domain.SavedPlace;
import com.wanderlog.api.Repositories.SavedPlaceRepository;
import com.wanderlog.api.Services.SavedPlaceService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class SavedPlaceServiceImpl implements SavedPlaceService {
    private final SavedPlaceRepository savedPlaceRepository;

    @Override public List<SavedPlace> retrieveAllSavedPlaces() { return savedPlaceRepository.findAll(); }
    @Override public SavedPlace retrieveSavedPlace(Long id) { return savedPlaceRepository.findById(id).orElse(null); }
    @Override public SavedPlace addSavedPlace(SavedPlace savedPlace) { return savedPlaceRepository.save(savedPlace); }
    @Override public void removeSavedPlace(Long id) { savedPlaceRepository.deleteById(id); }
    @Override public SavedPlace modifySavedPlace(SavedPlace savedPlace) { return savedPlaceRepository.save(savedPlace); }
}
