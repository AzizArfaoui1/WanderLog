package com.wanderlog.api.Mappers;

import com.wanderlog.api.Domain.User;
import com.wanderlog.api.DTO.Request.UserRequestDTO;
import com.wanderlog.api.DTO.Response.UserResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = CountryMapper.class)
public interface UserMapper {
    UserResponseDTO toDto(User user);

    @Mapping(target = "homeCountry", ignore = true)
    User toEntity(UserRequestDTO userDto);
}
