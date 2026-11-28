package com.wanderlog.api.ServicesImpl;

import com.wanderlog.api.Domain.VisitMedia;
import com.wanderlog.api.Repositories.VisitMediaRepository;
import com.wanderlog.api.Services.VisitMediaService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class VisitMediaServiceImpl implements VisitMediaService {
    private final VisitMediaRepository visitMediaRepository;

    @Override public List<VisitMedia> retrieveAllVisitMedias() { return visitMediaRepository.findAll(); }
    @Override public VisitMedia retrieveVisitMedia(Long id) { return visitMediaRepository.findById(id).orElse(null); }
    @Override public VisitMedia addVisitMedia(VisitMedia visitMedia) { return visitMediaRepository.save(visitMedia); }
    @Override public void removeVisitMedia(Long id) { visitMediaRepository.deleteById(id); }
    @Override public VisitMedia modifyVisitMedia(VisitMedia visitMedia) { return visitMediaRepository.save(visitMedia); }
}
