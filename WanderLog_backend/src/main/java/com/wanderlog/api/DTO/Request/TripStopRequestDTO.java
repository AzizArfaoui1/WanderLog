package com.wanderlog.api.DTO.Request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TripStopRequestDTO {
    private int dayIndex;
    private int position;
    private int plannedMinutes;
    private Long placeId;
    private Long tripId;
}

