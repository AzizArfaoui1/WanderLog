package com.wanderlog.api.ServicesImpl;
import com.wanderlog.api.Domain.*; import com.wanderlog.api.DTO.Request.VisitRequestDTO; import com.wanderlog.api.DTO.Response.VisitResponseDTO; import com.wanderlog.api.Mappers.VisitMapper; import com.wanderlog.api.Repositories.*; import com.wanderlog.api.Services.VisitService; import lombok.AllArgsConstructor; import org.springframework.stereotype.Service; import java.util.List;
@Service @AllArgsConstructor public class VisitServiceImpl implements VisitService {
 private final VisitRepository repo; private final UserRepository userRepository; private final TripRepository tripRepository; private final PlaceRepository placeRepository; private final VisitMapper mapper;
 public List<VisitResponseDTO> retrieveAllVisits(){return repo.findAll().stream().map(mapper::toDto).toList();}
 public VisitResponseDTO retrieveVisit(Long id){return repo.findById(id).map(mapper::toDto).orElse(null);}
 public VisitResponseDTO addVisit(VisitRequestDTO r){return mapper.toDto(repo.save(mapAndResolveAssociations(r)));}
 public void removeVisit(Long id){repo.deleteById(id);}
 public VisitResponseDTO modifyVisit(Long id,VisitRequestDTO r){Visit e=mapAndResolveAssociations(r);e.setId(id);return mapper.toDto(repo.save(e));}
 private Visit mapAndResolveAssociations(VisitRequestDTO r){Visit e=mapper.toEntity(r);if(r.getUserId()!=null)e.setUser(userRepository.findById(r.getUserId()).orElseThrow(()->new RuntimeException("Utilisateur introuvable")));if(r.getTripId()!=null)e.setTrip(tripRepository.findById(r.getTripId()).orElseThrow(()->new RuntimeException("Voyage introuvable")));if(r.getPlaceId()!=null)e.setPlace(placeRepository.findById(r.getPlaceId()).orElseThrow(()->new RuntimeException("Lieu introuvable")));return e;}
}