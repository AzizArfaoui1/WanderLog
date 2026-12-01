package com.wanderlog.api.ServicesImpl;

import com.wanderlog.api.Domain.City;
import com.wanderlog.api.Domain.Country;
import com.wanderlog.api.Domain.Place;
import com.wanderlog.api.DTO.Request.PlaceRequestDTO;
import com.wanderlog.api.DTO.Response.PlaceResponseDTO;
import com.wanderlog.api.Mappers.PlaceMapper;
import com.wanderlog.api.Repositories.CityRepository;
import com.wanderlog.api.Repositories.CountryRepository;
import com.wanderlog.api.Repositories.PlaceRepository;
import com.wanderlog.api.Services.PlaceService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class PlaceServiceImpl implements PlaceService {
    private final PlaceRepository placeRepository;
    private final CityRepository cityRepository;
    private final CountryRepository countryRepository;
    private final PlaceMapper placeMapper;

    @Override public List<PlaceResponseDTO> retrieveAllPlaces() { return placeRepository.findAll().stream().map(placeMapper::toDto).toList(); }
    @Override public PlaceResponseDTO retrievePlace(Long id) { return placeRepository.findById(id).map(placeMapper::toDto).orElse(null); }
    @Override public PlaceResponseDTO addPlace(PlaceRequestDTO request) { return placeMapper.toDto(placeRepository.save(mapAndResolveAssociations(request))); }
    @Override public void removePlace(Long id) { placeRepository.deleteById(id); }
    @Override public PlaceResponseDTO modifyPlace(Long id, PlaceRequestDTO request) { Place place = mapAndResolveAssociations(request); place.setId(id); return placeMapper.toDto(placeRepository.save(place)); }

    private Place mapAndResolveAssociations(PlaceRequestDTO request) {
        Place place = placeMapper.toEntity(request);
        if (request.getCityId() != null) place.setCity(cityRepository.findById(request.getCityId()).orElseThrow(() -> new RuntimeException("Ville introuvable : " + request.getCityId())));
        if (request.getCountryId() != null) place.setCountry(countryRepository.findById(request.getCountryId()).orElseThrow(() -> new RuntimeException("Pays introuvable : " + request.getCountryId())));
        return place;
    }
}
