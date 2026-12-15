package com.wanderlog.api.Mappers;

import com.wanderlog.api.Domain.PlaceTranslation;
import com.wanderlog.api.DTO.Request.PlaceTranslationRequestDTO;
import com.wanderlog.api.DTO.Response.PlaceTranslationResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PlaceTranslationMapper {
    @Mapping(target = "placeId", source = "place.id")
    PlaceTranslationResponseDTO toDto(PlaceTranslation placetranslation);

    @Mapping(target = "place", ignore = true)
    PlaceTranslation toEntity(PlaceTranslationRequestDTO dto);
}

