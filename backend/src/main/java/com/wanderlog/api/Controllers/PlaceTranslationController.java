package com.wanderlog.api.Controllers;

import com.wanderlog.api.DTO.Request.PlaceTranslationRequestDTO;
import com.wanderlog.api.DTO.Response.PlaceTranslationResponseDTO;
import com.wanderlog.api.Services.PlaceTranslationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/place-translations")
public class PlaceTranslationController {
    private final PlaceTranslationService service;

    @GetMapping
    public List<PlaceTranslationResponseDTO> retrieveAll() {
        return service.retrieveAllPlaceTranslations();
    }

    @GetMapping("/{id}")
    public PlaceTranslationResponseDTO retrieve(@PathVariable Long id) {
        return service.retrievePlaceTranslation(id);
    }

    @PostMapping
    public PlaceTranslationResponseDTO add(@RequestBody PlaceTranslationRequestDTO request) {
        return service.addPlaceTranslation(request);
    }

    @PutMapping("/{id}")
    public PlaceTranslationResponseDTO modify(@PathVariable Long id, @RequestBody PlaceTranslationRequestDTO request) {
        return service.modifyPlaceTranslation(id, request);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        service.removePlaceTranslation(id);
    }
}