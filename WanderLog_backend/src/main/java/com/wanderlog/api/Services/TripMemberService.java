package com.wanderlog.api.Services;

import com.wanderlog.api.DTO.Request.TripMemberRequestDTO;
import com.wanderlog.api.DTO.Response.TripMemberResponseDTO;
import com.wanderlog.api.Enums.TripRole;
import java.util.List;

public interface TripMemberService {
    List<TripMemberResponseDTO> retrieveAllTripMembers();
    TripMemberResponseDTO retrieveTripMember(Long id);
    TripMemberResponseDTO addTripMember(TripMemberRequestDTO tripMember);
    void removeTripMember(Long id);
    TripMemberResponseDTO modifyTripMember(Long id, TripMemberRequestDTO tripMember);
    TripMemberResponseDTO affecterUtilisateurAuTrip(Long idTrip, Long idUser, TripRole role);
    void desaffecterUtilisateurDuTrip(Long idTrip, Long idUser);
}
