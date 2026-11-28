package com.wanderlog.api.Services;

import com.wanderlog.api.Domain.Country;
import java.util.List;

public interface CountryService {
    List<Country> retrieveAllCountries();
    Country retrieveCountry(Long id);
    Country addCountry(Country country);
    void removeCountry(Long id);
    Country modifyCountry(Country country);
}
