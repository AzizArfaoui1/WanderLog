package com.wanderlog.api.Services;

import com.wanderlog.api.Domain.City;
import java.util.List;

public interface CityService {
    List<City> retrieveAllCities();
    City retrieveCity(Long id);
    City addCity(City city);
    void removeCity(Long id);
    City modifyCity(City city);
}
