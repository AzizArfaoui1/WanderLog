package com.wanderlog.api.Mappers;

import com.wanderlog.api.Domain.Place;
import com.wanderlog.api.DTO.Request.PlaceRequestDTO;
import com.wanderlog.api.DTO.Response.PlaceResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PlaceMapper {
    @Mapping(target = "cityId", source = "city.id")
    @Mapping(target = "countryId", source = "country.id")
    PlaceResponseDTO toDto(Place place);

    @Mapping(target = "city", ignore = true)
    @Mapping(target = "country", ignore = true)
    Place toEntity(PlaceRequestDTO dto);
}

