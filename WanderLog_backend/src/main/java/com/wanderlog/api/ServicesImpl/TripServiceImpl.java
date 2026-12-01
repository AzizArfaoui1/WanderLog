package com.wanderlog.api.ServicesImpl;
import com.wanderlog.api.Domain.*; import com.wanderlog.api.DTO.Request.TripRequestDTO; import com.wanderlog.api.DTO.Response.TripResponseDTO; import com.wanderlog.api.Mappers.TripMapper; import com.wanderlog.api.Repositories.*; import com.wanderlog.api.Services.TripService; import lombok.AllArgsConstructor; import org.springframework.stereotype.Service; import java.util.List;
@Service @AllArgsConstructor public class TripServiceImpl implements TripService {
 private final TripRepository repo; private final UserRepository userRepository; private final TripMapper mapper;
 public List<TripResponseDTO> retrieveAllTrips(){return repo.findAll().stream().map(mapper::toDto).toList();}
 public TripResponseDTO retrieveTrip(Long id){return repo.findById(id).map(mapper::toDto).orElse(null);}
 public TripResponseDTO addTrip(TripRequestDTO r){return mapper.toDto(repo.save(mapAndResolveAssociations(r)));}
 public void removeTrip(Long id){repo.deleteById(id);}
 public TripResponseDTO modifyTrip(Long id,TripRequestDTO r){Trip e=mapAndResolveAssociations(r);e.setId(id);return mapper.toDto(repo.save(e));}
 private Trip mapAndResolveAssociations(TripRequestDTO r){Trip e=mapper.toEntity(r);if(r.getUserId()!=null)e.setUser(userRepository.findById(r.getUserId()).orElseThrow(()->new RuntimeException("Utilisateur introuvable")));return e;}
}