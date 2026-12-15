package com.wanderlog.api.DTO.Request;

import com.wanderlog.api.Enums.TripRole;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TripMemberRequestDTO {
    private TripRole role;
    private Long tripId;
    private Long userId;
}

