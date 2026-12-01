package com.wanderlog.api.Services;

import com.wanderlog.api.DTO.Request.CountryRequestDTO;
import com.wanderlog.api.DTO.Response.CountryResponseDTO;
import java.util.List;

public interface CountryService {
    List<CountryResponseDTO> retrieveAllCountries();
    CountryResponseDTO retrieveCountry(Long id);
    CountryResponseDTO addCountry(CountryRequestDTO country);
    void removeCountry(Long id);
    CountryResponseDTO modifyCountry(Long id, CountryRequestDTO country);
}
