package com.wanderlog.api.DTO.Request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CityRequestDTO {
    private String name;
    private Double latitude;
    private Double longitude;
    private Long countryId;
}

