package com.wanderlog.api.ServicesImpl;

import com.wanderlog.api.Domain.Country;
import com.wanderlog.api.Repositories.CountryRepository;
import com.wanderlog.api.Services.CountryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class CountryServiceImpl implements CountryService {
    private final CountryRepository countryRepository;

    @Override public List<Country> retrieveAllCountries() { return countryRepository.findAll(); }
    @Override public Country retrieveCountry(Long id) { return countryRepository.findById(id).orElse(null); }
    @Override public Country addCountry(Country country) { return countryRepository.save(country); }
    @Override public void removeCountry(Long id) { countryRepository.deleteById(id); }
    @Override public Country modifyCountry(Country country) { return countryRepository.save(country); }
}
