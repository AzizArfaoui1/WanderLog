package com.wanderlog.api.Repositories;

import com.wanderlog.api.Domain.TripMember;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TripMemberRepository extends JpaRepository<TripMember, Long> {
    java.util.Optional<TripMember> findByTrip_IdAndUser_Id(Long tripId, Long userId);
}
