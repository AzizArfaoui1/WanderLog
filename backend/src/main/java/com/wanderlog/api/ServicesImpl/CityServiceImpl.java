package com.wanderlog.api.ServicesImpl;

import com.wanderlog.api.Domain.City;
import com.wanderlog.api.Domain.Country;
import com.wanderlog.api.DTO.Request.CityRequestDTO;
import com.wanderlog.api.DTO.Response.CityResponseDTO;
import com.wanderlog.api.Mappers.CityMapper;
import com.wanderlog.api.Repositories.CityRepository;
import com.wanderlog.api.Repositories.CountryRepository;
import com.wanderlog.api.Services.CityService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class CityServiceImpl implements CityService {
    private final CityRepository cityRepository;
    private final CountryRepository countryRepository;
    private final CityMapper cityMapper;

    @Override public List<CityResponseDTO> retrieveAllCities() { return cityRepository.findAll().stream().map(cityMapper::toDto).toList(); }
    @Override public CityResponseDTO retrieveCity(Long id) { return cityRepository.findById(id).map(cityMapper::toDto).orElse(null); }
    @Override public CityResponseDTO addCity(CityRequestDTO request) { return cityMapper.toDto(cityRepository.save(mapAndResolveAssociations(request))); }
    @Override public void removeCity(Long id) { cityRepository.deleteById(id); }
    @Override public CityResponseDTO modifyCity(Long id, CityRequestDTO request) { City city = mapAndResolveAssociations(request); city.setId(id); return cityMapper.toDto(cityRepository.save(city)); }

    private City mapAndResolveAssociations(CityRequestDTO request) {
        City city = cityMapper.toEntity(request);
        if (request.getCountryId() != null) {
            Country country = countryRepository.findById(request.getCountryId())
                    .orElseThrow(() -> new RuntimeException("Pays introuvable : " + request.getCountryId()));
            city.setCountry(country);
        }
        return city;
    }
}
