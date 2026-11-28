package com.wanderlog.api.DTO;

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
public class UserDto {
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
    private CountryDto homeCountry;
    private boolean isPrivate;
    private Set<TravelStyle> travelStyles;
}
