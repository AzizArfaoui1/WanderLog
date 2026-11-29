package com.wanderlog.api.DTO.Response;

import com.wanderlog.api.Enums.TravelStyle;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDTO {
    private Long id;
    private String username;
    private String email;
    private String bio;
    private String role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private boolean emailVerified;
    private String locale;
    private CountryResponseDTO homeCountry;
    private boolean isPrivate;
    private Set<TravelStyle> travelStyles;
}
