package com.wanderlog.api.Services;

import com.wanderlog.api.Domain.TripMember;
import com.wanderlog.api.Enums.TripRole;

public interface TripMemberService {
    TripMember affecterUtilisateurAuTrip(Long idTrip, Long idUser, TripRole role);
    void desaffecterUtilisateurDuTrip(Long idTrip, Long idUser);
}
