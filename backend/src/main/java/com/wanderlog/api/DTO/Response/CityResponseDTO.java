package com.wanderlog.api.DTO.Response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CityResponseDTO {
    private Long id;
    private String name;
    private Double latitude;
    private Double longitude;
    private Long countryId;
}

