package com.wanderlog.api.Mappers;

import com.wanderlog.api.Domain.City;
import com.wanderlog.api.DTO.Request.CityRequestDTO;
import com.wanderlog.api.DTO.Response.CityResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CityMapper {
    @Mapping(target = "countryId", source = "country.id")
    CityResponseDTO toDto(City city);

    @Mapping(target = "country", ignore = true)
    City toEntity(CityRequestDTO dto);
}

