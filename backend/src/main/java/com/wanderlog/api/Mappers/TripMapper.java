package com.wanderlog.api.Mappers;

import com.wanderlog.api.Domain.Trip;
import com.wanderlog.api.DTO.Request.TripRequestDTO;
import com.wanderlog.api.DTO.Response.TripResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TripMapper {
    @Mapping(target = "userId", source = "user.id")
    TripResponseDTO toDto(Trip trip);

    @Mapping(target = "user", ignore = true)
    Trip toEntity(TripRequestDTO dto);
}

