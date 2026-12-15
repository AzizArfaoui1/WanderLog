package com.wanderlog.api.Services;

import com.wanderlog.api.DTO.Request.VisitMediaRequestDTO;
import com.wanderlog.api.DTO.Response.VisitMediaResponseDTO;
import java.util.List;

public interface VisitMediaService {
    List<VisitMediaResponseDTO> retrieveAllVisitMedias();
    VisitMediaResponseDTO retrieveVisitMedia(Long id);
    VisitMediaResponseDTO addVisitMedia(VisitMediaRequestDTO visitMedia);
    void removeVisitMedia(Long id);
    VisitMediaResponseDTO modifyVisitMedia(Long id, VisitMediaRequestDTO visitMedia);
}
