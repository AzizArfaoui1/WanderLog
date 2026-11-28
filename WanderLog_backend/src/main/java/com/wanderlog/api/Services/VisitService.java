package com.wanderlog.api.Services;

import com.wanderlog.api.Domain.Visit;
import java.util.List;

public interface VisitService {
    List<Visit> retrieveAllVisits();
    Visit retrieveVisit(Long id);
    Visit addVisit(Visit visit);
    void removeVisit(Long id);
    Visit modifyVisit(Visit visit);
}
