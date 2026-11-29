package com.wanderlog.api.Mappers;

import com.wanderlog.api.Domain.VisitMedia;
import com.wanderlog.api.DTO.Request.VisitMediaRequestDTO;
import com.wanderlog.api.DTO.Response.VisitMediaResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VisitMediaMapper {
    @Mapping(target = "visitId", source = "visit.id")
    VisitMediaResponseDTO toDto(VisitMedia visitmedia);

    @Mapping(target = "visit", ignore = true)
    VisitMedia toEntity(VisitMediaRequestDTO dto);
}

