package com.wanderlog.api.ServicesImpl;
import com.wanderlog.api.Domain.*; import com.wanderlog.api.DTO.Request.VisitMediaRequestDTO; import com.wanderlog.api.DTO.Response.VisitMediaResponseDTO; import com.wanderlog.api.Mappers.VisitMediaMapper; import com.wanderlog.api.Repositories.*; import com.wanderlog.api.Services.VisitMediaService; import lombok.AllArgsConstructor; import org.springframework.stereotype.Service; import java.util.List;
@Service @AllArgsConstructor public class VisitMediaServiceImpl implements VisitMediaService {
 private final VisitMediaRepository repo; private final VisitRepository visitRepository; private final VisitMediaMapper mapper;
 public List<VisitMediaResponseDTO> retrieveAllVisitMedias(){return repo.findAll().stream().map(mapper::toDto).toList();}
 public VisitMediaResponseDTO retrieveVisitMedia(Long id){return repo.findById(id).map(mapper::toDto).orElse(null);}
 public VisitMediaResponseDTO addVisitMedia(VisitMediaRequestDTO r){return mapper.toDto(repo.save(mapAndResolveAssociations(r)));}
 public void removeVisitMedia(Long id){repo.deleteById(id);}
 public VisitMediaResponseDTO modifyVisitMedia(Long id,VisitMediaRequestDTO r){VisitMedia e=mapAndResolveAssociations(r);e.setId(id);return mapper.toDto(repo.save(e));}
 private VisitMedia mapAndResolveAssociations(VisitMediaRequestDTO r){VisitMedia e=mapper.toEntity(r);if(r.getVisitId()!=null)e.setVisit(visitRepository.findById(r.getVisitId()).orElseThrow(()->new RuntimeException("Visite introuvable")));return e;}
}