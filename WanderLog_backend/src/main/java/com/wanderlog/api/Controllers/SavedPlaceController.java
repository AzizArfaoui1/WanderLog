package com.wanderlog.api.Controllers;

import com.wanderlog.api.DTO.Request.SavedPlaceRequestDTO;
import com.wanderlog.api.DTO.Response.SavedPlaceResponseDTO;
import com.wanderlog.api.Services.SavedPlaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/saved-places")
public class SavedPlaceController {
    private final SavedPlaceService service;

    @GetMapping
    public List<SavedPlaceResponseDTO> retrieveAll() {
        return service.retrieveAllSavedPlaces();
    }

    @GetMapping("/{id}")
    public SavedPlaceResponseDTO retrieve(@PathVariable Long id) {
        return service.retrieveSavedPlace(id);
    }

    @PostMapping
    public SavedPlaceResponseDTO add(@RequestBody SavedPlaceRequestDTO request) {
        return service.addSavedPlace(request);
    }

    @PutMapping("/{id}")
    public SavedPlaceResponseDTO modify(@PathVariable Long id, @RequestBody SavedPlaceRequestDTO request) {
        return service.modifySavedPlace(id, request);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        service.removeSavedPlace(id);
    }
}