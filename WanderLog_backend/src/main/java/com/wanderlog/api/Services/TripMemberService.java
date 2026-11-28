package com.wanderlog.api.Services;

import com.wanderlog.api.Domain.TripMember;
import com.wanderlog.api.Enums.TripRole;
import java.util.List;

public interface TripMemberService {
    List<TripMember> retrieveAllTripMembers();
    TripMember retrieveTripMember(Long id);
    TripMember addTripMember(TripMember tripMember);
    void removeTripMember(Long id);
    TripMember modifyTripMember(TripMember tripMember);
    TripMember affecterUtilisateurAuTrip(Long idTrip, Long idUser, TripRole role);
    void desaffecterUtilisateurDuTrip(Long idTrip, Long idUser);
}
