package com.wanderlog.api.Services;

import com.wanderlog.api.DTO.Request.VisitRequestDTO;
import com.wanderlog.api.DTO.Response.VisitResponseDTO;
import java.util.List;

public interface VisitService {
    List<VisitResponseDTO> retrieveAllVisits();
    VisitResponseDTO retrieveVisit(Long id);
    VisitResponseDTO addVisit(VisitRequestDTO visit);
    void removeVisit(Long id);
    VisitResponseDTO modifyVisit(Long id, VisitRequestDTO visit);
}
