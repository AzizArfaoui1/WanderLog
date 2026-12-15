package com.wanderlog.api.DTO.Request;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VisitMediaRequestDTO {
    private String storagePath;
    private String blurhash;
    private LocalDateTime takenAt;
    private Long visitId;
}

