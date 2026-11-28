package com.wanderlog.api.ServicesImpl;

import com.wanderlog.api.Domain.Trip;
import com.wanderlog.api.Domain.TripMember;
import com.wanderlog.api.Domain.User;
import com.wanderlog.api.Enums.TripRole;
import com.wanderlog.api.Repositories.TripMemberRepository;
import com.wanderlog.api.Repositories.TripRepository;
import com.wanderlog.api.Repositories.UserRepository;
import com.wanderlog.api.Services.TripMemberService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class TripMemberServiceImpl implements TripMemberService {
    private final TripMemberRepository tripMemberRepository;
    private final TripRepository tripRepository;
    private final UserRepository userRepository;

    public TripMemberServiceImpl(TripMemberRepository tripMemberRepository,
                                 TripRepository tripRepository,
                                 UserRepository userRepository) {
        this.tripMemberRepository = tripMemberRepository;
        this.tripRepository = tripRepository;
        this.userRepository = userRepository;
    }

    @Override public List<TripMember> retrieveAllTripMembers() { return tripMemberRepository.findAll(); }
    @Override public TripMember retrieveTripMember(Long id) { return tripMemberRepository.findById(id).orElse(null); }
    @Override public TripMember addTripMember(TripMember tripMember) { return tripMemberRepository.save(tripMember); }
    @Override public void removeTripMember(Long id) { tripMemberRepository.deleteById(id); }
    @Override public TripMember modifyTripMember(TripMember tripMember) { return tripMemberRepository.save(tripMember); }

    @Override
    public TripMember affecterUtilisateurAuTrip(Long idTrip, Long idUser, TripRole role) {
        Trip trip = tripRepository.findById(idTrip)
                .orElseThrow(() -> new RuntimeException("Voyage introuvable : " + idTrip));
        User user = userRepository.findById(idUser)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable : " + idUser));

        TripMember membership = new TripMember();
        membership.setTrip(trip);
        membership.setUser(user);
        membership.setRole(role);
        // TripMember porte les clés étrangères : on sauvegarde l'association.
        return tripMemberRepository.save(membership);
    }

    @Override
    public void desaffecterUtilisateurDuTrip(Long idTrip, Long idUser) {
        TripMember membership = tripMemberRepository.findByTrip_IdAndUser_Id(idTrip, idUser)
                .orElseThrow(() -> new RuntimeException("Cet utilisateur n'est pas membre de ce voyage"));
        // Seule la ligne d'association est supprimée, les deux entités restent en base.
        tripMemberRepository.delete(membership);
    }
}
