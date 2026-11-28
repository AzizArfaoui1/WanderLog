package com.wanderlog.api.ServicesImpl;

import com.wanderlog.api.Domain.Visit;
import com.wanderlog.api.Repositories.VisitRepository;
import com.wanderlog.api.Services.VisitService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class VisitServiceImpl implements VisitService {
    private final VisitRepository visitRepository;

    @Override public List<Visit> retrieveAllVisits() { return visitRepository.findAll(); }
    @Override public Visit retrieveVisit(Long id) { return visitRepository.findById(id).orElse(null); }
    @Override public Visit addVisit(Visit visit) { return visitRepository.save(visit); }
    @Override public void removeVisit(Long id) { visitRepository.deleteById(id); }
    @Override public Visit modifyVisit(Visit visit) { return visitRepository.save(visit); }
}
