package com.wanderlog.api.Controllers;

import com.wanderlog.api.DTO.Request.TripMemberRequestDTO;
import com.wanderlog.api.DTO.Response.TripMemberResponseDTO;
import com.wanderlog.api.Services.TripMemberService;
import com.wanderlog.api.Enums.TripRole;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/trip-members")
public class TripMemberController {
    private final TripMemberService service;

    @GetMapping
    public List<TripMemberResponseDTO> retrieveAll() {
        return service.retrieveAllTripMembers();
    }

    @GetMapping("/{id}")
    public TripMemberResponseDTO retrieve(@PathVariable Long id) {
        return service.retrieveTripMember(id);
    }

    @PostMapping
    public TripMemberResponseDTO add(@RequestBody TripMemberRequestDTO request) {
        return service.addTripMember(request);
    }

    @PutMapping("/{id}")
    public TripMemberResponseDTO modify(@PathVariable Long id, @RequestBody TripMemberRequestDTO request) {
        return service.modifyTripMember(id, request);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        service.removeTripMember(id);
    }

    @PostMapping("/trips/{tripId}/users/{userId}")
    public TripMemberResponseDTO affectUserToTrip(@PathVariable Long tripId,
                                                   @PathVariable Long userId,
                                                   @RequestParam TripRole role) {
        return service.affecterUtilisateurAuTrip(tripId, userId, role);
    }

    @DeleteMapping("/trips/{tripId}/users/{userId}")
    public void removeUserFromTrip(@PathVariable Long tripId, @PathVariable Long userId) {
        service.desaffecterUtilisateurDuTrip(tripId, userId);
    }
}
