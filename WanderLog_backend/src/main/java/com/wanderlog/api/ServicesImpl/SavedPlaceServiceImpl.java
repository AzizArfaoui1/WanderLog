package com.wanderlog.api.ServicesImpl;
import com.wanderlog.api.Domain.*; import com.wanderlog.api.DTO.Request.SavedPlaceRequestDTO; import com.wanderlog.api.DTO.Response.SavedPlaceResponseDTO; import com.wanderlog.api.Mappers.SavedPlaceMapper; import com.wanderlog.api.Repositories.*; import com.wanderlog.api.Services.SavedPlaceService; import lombok.AllArgsConstructor; import org.springframework.stereotype.Service; import java.util.List;
@Service @AllArgsConstructor public class SavedPlaceServiceImpl implements SavedPlaceService {
 private final SavedPlaceRepository repo; private final UserRepository userRepository; private final PlaceRepository placeRepository; private final SavedPlaceMapper mapper;
 public List<SavedPlaceResponseDTO> retrieveAllSavedPlaces(){return repo.findAll().stream().map(mapper::toDto).toList();}
 public SavedPlaceResponseDTO retrieveSavedPlace(Long id){return repo.findById(id).map(mapper::toDto).orElse(null);}
 public SavedPlaceResponseDTO addSavedPlace(SavedPlaceRequestDTO r){return mapper.toDto(repo.save(mapAndResolveAssociations(r)));}
 public void removeSavedPlace(Long id){repo.deleteById(id);}
 public SavedPlaceResponseDTO modifySavedPlace(Long id,SavedPlaceRequestDTO r){SavedPlace e=mapAndResolveAssociations(r);e.setId(id);return mapper.toDto(repo.save(e));}
 private SavedPlace mapAndResolveAssociations(SavedPlaceRequestDTO r){SavedPlace e=mapper.toEntity(r);if(r.getUserId()!=null)e.setUser(userRepository.findById(r.getUserId()).orElseThrow(()->new RuntimeException("Utilisateur introuvable")));if(r.getPlaceId()!=null)e.setPlace(placeRepository.findById(r.getPlaceId()).orElseThrow(()->new RuntimeException("Lieu introuvable")));return e;}
}