package com.wanderlog.api.DTO.Request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SavedPlaceRequestDTO {
    private String note;
    private Long userId;
    private Long placeId;
}

