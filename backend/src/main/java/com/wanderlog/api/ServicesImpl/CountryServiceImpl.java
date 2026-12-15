package com.wanderlog.api.ServicesImpl;

import com.wanderlog.api.DTO.Request.CountryRequestDTO;
import com.wanderlog.api.DTO.Response.CountryResponseDTO;
import com.wanderlog.api.Domain.Country;
import com.wanderlog.api.Mappers.CountryMapper;
import com.wanderlog.api.Repositories.CountryRepository;
import com.wanderlog.api.Services.CountryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class CountryServiceImpl implements CountryService {
    private final CountryRepository countryRepository;
    private final CountryMapper countryMapper;

    @Override public List<CountryResponseDTO> retrieveAllCountries() { return countryRepository.findAll().stream().map(countryMapper::toDto).toList(); }
    @Override public CountryResponseDTO retrieveCountry(Long id) { return countryRepository.findById(id).map(countryMapper::toDto).orElse(null); }
    @Override public CountryResponseDTO addCountry(CountryRequestDTO request) { return countryMapper.toDto(countryRepository.save(countryMapper.toEntity(request))); }
    @Override public void removeCountry(Long id) { countryRepository.deleteById(id); }
    @Override public CountryResponseDTO modifyCountry(Long id, CountryRequestDTO request) { Country country = countryMapper.toEntity(request); country.setId(id); return countryMapper.toDto(countryRepository.save(country)); }
}
