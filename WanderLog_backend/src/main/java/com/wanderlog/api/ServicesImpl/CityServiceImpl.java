package com.wanderlog.api.ServicesImpl;

import com.wanderlog.api.Domain.City;
import com.wanderlog.api.Repositories.CityRepository;
import com.wanderlog.api.Services.CityService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class CityServiceImpl implements CityService {
    private final CityRepository cityRepository;

    @Override public List<City> retrieveAllCities() { return cityRepository.findAll(); }
    @Override public City retrieveCity(Long id) { return cityRepository.findById(id).orElse(null); }
    @Override public City addCity(City city) { return cityRepository.save(city); }
    @Override public void removeCity(Long id) { cityRepository.deleteById(id); }
    @Override public City modifyCity(City city) { return cityRepository.save(city); }
}
