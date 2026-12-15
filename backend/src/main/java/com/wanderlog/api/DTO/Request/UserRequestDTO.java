package com.wanderlog.api.DTO.Request;

import com.wanderlog.api.Enums.TravelStyle;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDTO {
    private String username;
    private String email;
    private String bio;
    private String locale;
    private Long homeCountryId;
    private boolean isPrivate;
    private Set<TravelStyle> travelStyles;
}
