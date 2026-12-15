package com.wanderlog.api.DTO.Response;

import com.wanderlog.api.Enums.Continent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CountryResponseDTO {
    private Long id;
    private String iso2;
    private String name;
    private Continent continent;
}

