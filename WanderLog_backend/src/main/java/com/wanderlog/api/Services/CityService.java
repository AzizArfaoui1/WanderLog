package com.wanderlog.api.Services;

import com.wanderlog.api.DTO.Request.CityRequestDTO;
import com.wanderlog.api.DTO.Response.CityResponseDTO;
import java.util.List;

public interface CityService {
    List<CityResponseDTO> retrieveAllCities();
    CityResponseDTO retrieveCity(Long id);
    CityResponseDTO addCity(CityRequestDTO city);
    void removeCity(Long id);
    CityResponseDTO modifyCity(Long id, CityRequestDTO city);
}
