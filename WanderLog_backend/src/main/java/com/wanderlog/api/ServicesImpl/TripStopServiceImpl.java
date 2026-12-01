package com.wanderlog.api.ServicesImpl;
import com.wanderlog.api.Domain.*; import com.wanderlog.api.DTO.Request.TripStopRequestDTO; import com.wanderlog.api.DTO.Response.TripStopResponseDTO; import com.wanderlog.api.Mappers.TripStopMapper; import com.wanderlog.api.Repositories.*; import com.wanderlog.api.Services.TripStopService; import lombok.AllArgsConstructor; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service @Transactional @AllArgsConstructor public class TripStopServiceImpl implements TripStopService {
 private final TripStopRepository repo; private final TripRepository tripRepository; private final PlaceRepository placeRepository; private final TripStopMapper mapper;
 public List<TripStopResponseDTO> retrieveAllTripStops(){return repo.findAll().stream().map(mapper::toDto).toList();}
 public TripStopResponseDTO retrieveTripStop(Long id){return repo.findById(id).map(mapper::toDto).orElse(null);}
 public TripStopResponseDTO addTripStop(TripStopRequestDTO r){return mapper.toDto(repo.save(mapAndResolveAssociations(r)));}
 public void removeTripStop(Long id){repo.deleteById(id);}
 public TripStopResponseDTO modifyTripStop(Long id,TripStopRequestDTO r){TripStop e=mapAndResolveAssociations(r);e.setId(id);return mapper.toDto(repo.save(e));}
 public TripStopResponseDTO affecterTripStopAUnTrip(Long idTripStop,Long idTrip){TripStop e=find(idTripStop);e.setTrip(tripRepository.findById(idTrip).orElseThrow(()->new RuntimeException("Voyage introuvable")));return mapper.toDto(repo.save(e));}
 public TripStopResponseDTO affecterPlaceAUnTripStop(Long idTripStop,Long idPlace){TripStop e=find(idTripStop);e.setPlace(placeRepository.findById(idPlace).orElseThrow(()->new RuntimeException("Lieu introuvable")));return mapper.toDto(repo.save(e));}
 public TripStopResponseDTO desaffecterTripStopDuTrip(Long id){TripStop e=find(id);e.setTrip(null);return mapper.toDto(repo.save(e));}
 public TripStopResponseDTO desaffecterPlaceDuTripStop(Long id){TripStop e=find(id);e.setPlace(null);return mapper.toDto(repo.save(e));}
 private TripStop mapAndResolveAssociations(TripStopRequestDTO r){TripStop e=mapper.toEntity(r);if(r.getTripId()!=null)e.setTrip(tripRepository.findById(r.getTripId()).orElseThrow(()->new RuntimeException("Voyage introuvable")));if(r.getPlaceId()!=null)e.setPlace(placeRepository.findById(r.getPlaceId()).orElseThrow(()->new RuntimeException("Lieu introuvable")));return e;}
 private TripStop find(Long id){return repo.findById(id).orElseThrow(()->new RuntimeException("Étape introuvable"));}
}