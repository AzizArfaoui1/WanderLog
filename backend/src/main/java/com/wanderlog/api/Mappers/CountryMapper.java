package com.wanderlog.api.Mappers;

import com.wanderlog.api.Domain.Country;
import com.wanderlog.api.DTO.Request.CountryRequestDTO;
import com.wanderlog.api.DTO.Response.CountryResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CountryMapper {

    CountryResponseDTO toDto(Country country);


    Country toEntity(CountryRequestDTO dto);
}

