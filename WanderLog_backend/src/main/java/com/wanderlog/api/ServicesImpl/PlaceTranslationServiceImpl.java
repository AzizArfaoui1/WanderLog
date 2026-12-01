package com.wanderlog.api.ServicesImpl;
import com.wanderlog.api.Domain.*; import com.wanderlog.api.DTO.Request.PlaceTranslationRequestDTO; import com.wanderlog.api.DTO.Response.PlaceTranslationResponseDTO; import com.wanderlog.api.Mappers.PlaceTranslationMapper; import com.wanderlog.api.Repositories.*; import com.wanderlog.api.Services.PlaceTranslationService; import lombok.AllArgsConstructor; import org.springframework.stereotype.Service; import java.util.List;
@Service @AllArgsConstructor public class PlaceTranslationServiceImpl implements PlaceTranslationService {
 private final PlaceTranslationRepository repo; private final PlaceRepository placeRepository; private final PlaceTranslationMapper mapper;
 public List<PlaceTranslationResponseDTO> retrieveAllPlaceTranslations(){return repo.findAll().stream().map(mapper::toDto).toList();}
 public PlaceTranslationResponseDTO retrievePlaceTranslation(Long id){return repo.findById(id).map(mapper::toDto).orElse(null);}
 public PlaceTranslationResponseDTO addPlaceTranslation(PlaceTranslationRequestDTO r){return mapper.toDto(repo.save(mapAndResolveAssociations(r)));}
 public void removePlaceTranslation(Long id){repo.deleteById(id);}
 public PlaceTranslationResponseDTO modifyPlaceTranslation(Long id,PlaceTranslationRequestDTO r){PlaceTranslation e=mapAndResolveAssociations(r);e.setId(id);return mapper.toDto(repo.save(e));}
 private PlaceTranslation mapAndResolveAssociations(PlaceTranslationRequestDTO r){PlaceTranslation e=mapper.toEntity(r);if(r.getPlaceId()!=null)e.setPlace(placeRepository.findById(r.getPlaceId()).orElseThrow(()->new RuntimeException("Lieu introuvable")));return e;}
}